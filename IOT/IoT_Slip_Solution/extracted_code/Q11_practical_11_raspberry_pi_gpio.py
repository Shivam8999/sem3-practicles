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
