# Slip 11 — IoT Practical Solution (Practical 11: Raspberry Pi GPIO Hardware Control using Python)

## Question

**Slip 11 (`CS-604-MJP` — Page 11, Q.2):**
> Q.2 Run some python programs on Pi like
> a) Light an LED through Python program
> b) Get input from two switches and switch on corresponding LEDs
> c) Flash an LED at a given on time and off time cycle, where the two times are taken from a file [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 11):**
> Q11. Run Python programs on Raspberry Pi to perform hardware GPIO interfacing:
> a) Light an LED through a Python program
> b) Get input from two switches and switch on corresponding LEDs
> c) Flash an LED at a given ON time and OFF time cycle, where the two times are taken from a file (times.txt).

---

## Answer

### 1. Aim
To write, execute, and analyze an interactive Python program on Raspberry Pi to perform hardware GPIO interfacing: lighting an LED, reading two push-button switches to drive corresponding LEDs, and flashing an LED using ON/OFF durations read from `times.txt`.

### 2. Software Requirements
- Hardware Platform: Raspberry Pi 4 Model B (Broadcom BCM2711, 40-pin extended GPIO header).
- Operating System: Raspberry Pi OS (Debian Linux based).
- Python Interpreter: Python 3.x.
- Hardware Control Library: `RPi.GPIO` library (configured in BCM pin-numbering mode).
- Standard Library: `time` (for sleep delays and interval timing).
- Parameter File: `times.txt` (specifying ON and OFF durations on separate lines).

### 3. Hardware / Component / Architecture Specification

| Component / Pin | BCM / Physical Pin | Direction / Mode | Description |
|---|---|---|---|
| Program A LED | GPIO 18 (Pin 12) | OUTPUT | Single LED indicator powered ON/OFF via keyboard prompt |
| Program B Switch 1 | GPIO 17 (Pin 11) | INPUT (PUD_DOWN) | Push button switch 1 with internal pull-down resistor |
| Program B Switch 2 | GPIO 27 (Pin 13) | INPUT (PUD_DOWN) | Push button switch 2 with internal pull-down resistor |
| Program B LED 1 | GPIO 22 (Pin 15) | OUTPUT | Indicator LED activated by pressing Switch 1 |
| Program B LED 2 | GPIO 23 (Pin 16) | OUTPUT | Indicator LED activated by pressing Switch 2 |
| Program C Flash LED | GPIO 24 (Pin 18) | OUTPUT | Flashing LED driven by file parameters (`times.txt`) |
| Current Limiting Resistors | 330Ω (x4) - Breadboard | Passive | Current protection in series with each LED anode |
| Tactile Push Buttons | SPST (x2) - Breadboard | Passive | Switches connected between 3.3V and GPIO input pins |

### 4. Procedure / Steps
1. Connect LEDs and tactile switches to Raspberry Pi GPIO header using breadboard and jumpers according to BCM pin numbers.
2. Create configuration file `times.txt` with line 1 = ON time (e.g., `1.0`) and line 2 = OFF time (e.g., `0.5`) in seconds.
3. Open terminal on Raspberry Pi and execute: `python3 practical_11_raspberry_pi_gpio.py`.
4. Option 1 (Light an LED): Drives GPIO 18 HIGH (+3.3V) turning ON the LED. Press Enter to extinguish LED and cleanup.
5. Option 2 (Switches and Corresponding LEDs): Configures GPIO 17 and 27 as inputs with internal pull-downs (`PUD_DOWN`). Pressing Switch 1 turns ON LED 1 (GPIO 22); pressing Switch 2 turns ON LED 2 (GPIO 23). Press `Ctrl+C` to return to menu.
6. Option 3 (Flash LED from File Data): Prompts for filename (`times.txt`), reads ON/OFF times, and toggles GPIO 24 continuously. Press `Ctrl+C` to stop.
7. Option 4: Exit menu cleanly.

### 5. Program Code (`practical_11_raspberry_pi_gpio.py`)

```python
# Combined program with menu for Slip 11
import RPi.GPIO as GPIO
import time

# Define GPIO pins (using BCM numbering)
LED_PIN = 18       # For program A
SW1_PIN = 17       # For program B (Switch 1)
SW2_PIN = 27       # For program B (Switch 2)
LED1_PIN = 22      # For program B (LED 1)
LED2_PIN = 23      # For program B (LED 2)
FLASH_LED_PIN = 24 # For program C

def setup_gpio():
    """Helper function to reset and set board mode."""
    GPIO.setmode(GPIO.BCM)
    GPIO.setwarnings(False)

def light_led():
    print("\n=== Light an LED ===")
    setup_gpio()

    # Set up pin as output
    GPIO.setup(LED_PIN, GPIO.OUT)

    print("Turning LED ON...")
    GPIO.output(LED_PIN, GPIO.HIGH)

    input("Press Enter to turn off the LED and return to menu...")

    GPIO.output(LED_PIN, GPIO.LOW)
    GPIO.cleanup()

def switch_controlled_leds():
    print("\n=== Switches and Corresponding LEDs ===")
    setup_gpio()

    # Set up LED pins as output
    GPIO.setup(LED1_PIN, GPIO.OUT)
    GPIO.setup(LED2_PIN, GPIO.OUT)

    # Set up Switch pins as input with internal pull-down resistors
    GPIO.setup(SW1_PIN, GPIO.IN, pull_up_down=GPIO.PUD_DOWN)
    GPIO.setup(SW2_PIN, GPIO.IN, pull_up_down=GPIO.PUD_DOWN)

    print("Press the switches to turn on their respective LEDs.")
    print("Press Ctrl+C in the terminal to exit this mode.")

    try:
        while True:
            # Check Switch 1
            if GPIO.input(SW1_PIN) == GPIO.HIGH:
                GPIO.output(LED1_PIN, GPIO.HIGH)
            else:
                GPIO.output(LED1_PIN, GPIO.LOW)

            # Check Switch 2
            if GPIO.input(SW2_PIN) == GPIO.HIGH:
                GPIO.output(LED2_PIN, GPIO.HIGH)
            else:
                GPIO.output(LED2_PIN, GPIO.LOW)

            time.sleep(0.1) # Small delay to debounce and reduce CPU load

    except KeyboardInterrupt:
        print("\nExiting switch mode...")
    finally:
        GPIO.cleanup()

def flash_led_from_file():
    print("\n=== Flash LED from File Data ===")
    filename = input("Enter filename containing times (e.g., times.txt): ")

    try:
        # Read the on and off times from the file
        with open(filename, 'r') as file:
            lines = file.readlines()
            on_time = float(lines[0].strip())
            off_time = float(lines[1].strip())

        print(f"File read successfully! ON Time: {on_time}s, OFF Time: {off_time}s")

        setup_gpio()
        GPIO.setup(FLASH_LED_PIN, GPIO.OUT)

        print("Flashing LED... Press Ctrl+C in the terminal to stop.")

        while True:
            GPIO.output(FLASH_LED_PIN, GPIO.HIGH)
            time.sleep(on_time)
            GPIO.output(FLASH_LED_PIN, GPIO.LOW)
            time.sleep(off_time)

    except FileNotFoundError:
        print(f"Error: File '{filename}' not found!")
        print("Hint: Create a text file with two lines. Line 1: ON time, Line 2: OFF time.")
    except ValueError:
        print("Error: The file must contain valid numbers on the first two lines.")
    except IndexError:
        print("Error: The file must have at least two lines of numbers.")
    except KeyboardInterrupt:
        print("\nStopped flashing...")
    finally:
        GPIO.cleanup()

# Main menu loop
while True:
    print("\n" + "="*50)
    print("SLIP 11 - RASPBERRY PI MENU")
    print("="*50)
    print("1. Light an LED")
    print("2. Switch on corresponding LEDs with buttons")
    print("3. Flash LED from times in a file")
    print("4. Exit")

    choice = input("\nEnter your choice (1-4): ")

    if choice == '1':
        light_led()
    elif choice == '2':
        switch_controlled_leds()
    elif choice == '3':
        flash_led_from_file()
    elif choice == '4':
        print("Goodbye!")
        break
    else:
        print("Invalid choice! Please try again.")
```

### 6. Expected Output

```text
==================================================
SLIP 11 - RASPBERRY PI MENU
==================================================
1. Light an LED
2. Switch on corresponding LEDs with buttons
3. Flash LED from times in a file
4. Exit

Enter your choice (1-4): 1
=== Light an LED ===
Turning LED ON...
Press Enter to turn off the LED and return to menu...
[Enter pressed - LED turns OFF]

Enter your choice (1-4): 2
=== Switches and Corresponding LEDs ===
Press the switches to turn on their respective LEDs.
Press Ctrl+C in the terminal to exit this mode.
[Switch 1 pressed -> LED 1 (GPIO 22) turns ON]
[Switch 2 pressed -> LED 2 (GPIO 23) turns ON]
^C
Exiting switch mode...

Enter your choice (1-4): 3
=== Flash LED from File Data ===
Enter filename containing times (e.g., times.txt): times.txt
File read successfully! ON Time: 1.0s, OFF Time: 0.5s
Flashing LED... Press Ctrl+C in the terminal to stop.
[LED turns ON for 1.0s, OFF for 0.5s continuously]
^C
Stopped flashing...

Enter your choice (1-4): 4
Goodbye!
```

### 7. Result

The Raspberry Pi GPIO control application was successfully implemented and verified using Python and the RPi.GPIO library. Direct digital output actuation, dual-switch input polling with internal pull-downs, and file-parameterized periodic LED flashing executed reliably with complete hardware stability.
