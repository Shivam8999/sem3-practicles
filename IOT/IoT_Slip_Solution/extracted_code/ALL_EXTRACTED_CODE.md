# Extracted IoT Practical Code (Questions 1–11 & Slips 1–20)

Extracted from `IoT Practical Assignment Solutions (1-11).pdf` and mapped to `Q.2` of all 20 pages in `CS-604-MJP_Practical On CS-601-MJ and 603 -SADP and IOT Practical Slips.pdf`.

## Slip-to-Practical Mapping

| Slip (Page) | Practical Question # | Extracted Code File |
|---|---|---|
| Slip 1 | Practical 1 (`Q1`) | `Q1_practical_1_wifi_scanner.ino` |
| Slip 2 | Practical 2 (`Q2`) | `Q2_practical_2_ultrasonic_distance_led.ino` |
| Slip 3 | Practical 3 (`Q3`) | `Q3_practical_3_vibration_sensor.ino` |
| Slip 4 | Practical 4 (`Q4`) | `Q4_practical_4_finger_touch_sensor.ino` |
| Slip 5 | Practical 5 (`Q5`) | `Q5_practical_5_wifi_connect.ino` |
| Slip 6 | Practical 6 (`Q6`) | `Q6_practical_6_dht11_temperature.ino` |
| Slip 7 | Practical 7 (`Q7`) | `Q7_practical_7_ldr_light_intensity.ino` |
| Slip 8 | Practical 8 (`Q8`) | `Q8_practical_8_linux_commands.sh` |
| Slip 9 | Practical 9 (`Q9`) | `Q9_practical_9_python_menu.py` |
| Slip 10 | Practical 10 (`Q10`) | `Q10_practical_10_python_programs.py` |
| Slip 11 | Practical 11 (`Q11`) | `Q11_practical_11_raspberry_pi_gpio.py` |
| Slip 12 | Practical 1 (`Q1`) | `Q1_practical_1_wifi_scanner.ino` |
| Slip 13 | Practical 2 (`Q2`) | `Q2_practical_2_ultrasonic_distance_led.ino` |
| Slip 14 | Practical 3 (`Q3`) | `Q3_practical_3_vibration_sensor.ino` |
| Slip 15 | Practical 4 (`Q4`) | `Q4_practical_4_finger_touch_sensor.ino` |
| Slip 16 | Practical 5 (`Q5`) | `Q5_practical_5_wifi_connect.ino` |
| Slip 17 | Practical 6 (`Q6`) | `Q6_practical_6_dht11_temperature.ino` |
| Slip 18 | Practical 7 (`Q7`) | `Q7_practical_7_ldr_light_intensity.ino` |
| Slip 19 | Practical 8 (`Q8`) | `Q8_practical_8_linux_commands.sh` |
| Slip 20 | Practical 9 (`Q9`) | `Q9_practical_9_python_menu.py` |

---

## Question 1: WiFi Network Scanner using Arduino / ESP8266

**Matching Slips:** Slip 1, Slip 12

**Question (1):**
> Q1. Write a program to sense and scan the available Wi-Fi networks in the vicinity using NodeMCU ESP8266.

**Extracted File:** [`Q1_practical_1_wifi_scanner.ino`](./Q1_practical_1_wifi_scanner.ino) (Original: `practical_1_wifi_scanner.ino`)

```cpp
#include <ESP8266WiFi.h>

void setup() {
  Serial.begin(115200);
  delay(1000);

  Serial.println("\nWiFi Network Scanner");
  Serial.println("====================");

  WiFi.mode(WIFI_STA);
  WiFi.disconnect();
  delay(100);
}

void loop() {
  Serial.println("\nScanning for networks...");

  int numNetworks = WiFi.scanNetworks();

  if (numNetworks == 0) {
    Serial.println("No networks found");
  } else {
    Serial.print("Found ");
    Serial.print(numNetworks);
    Serial.println(" networks:");
    Serial.println("-------------------");

    for (int i = 0; i < numNetworks; i++) {
      Serial.print(i + 1);
      Serial.print(": ");
      Serial.print(WiFi.SSID(i));
      Serial.print(" (");
      Serial.print(WiFi.RSSI(i));
      Serial.print(" dBm)");
      Serial.print(" [");
      Serial.print(getEncryptionType(WiFi.encryptionType(i)));
      Serial.print("]");
      Serial.print(" Channel: ");
      Serial.print(WiFi.channel(i));
      Serial.println();
      delay(10);
    }
  }

  Serial.println("-------------------");
  delay(10000);
}

String getEncryptionType(int encryptionType) {
  switch (encryptionType) {
    case ENC_TYPE_NONE: return "Open";
    case ENC_TYPE_WEP: return "WEP";
    case ENC_TYPE_TKIP: return "WPA-PSK (TKIP)";
    case ENC_TYPE_CCMP: return "WPA2-PSK (CCMP)";
    case ENC_TYPE_AUTO: return "WPA/WPA2-PSK";
    default: return "Unknown";
  }
}
```

---

## Question 2: Distance Measurement using Ultrasonic Sensor & LED Blink

**Matching Slips:** Slip 2, Slip 13

**Question (2):**
> Q2. Write a program to measure distance using an HC-SR04 ultrasonic sensor and dynamically modulate the blinking rate of an alert LED based on target proximity using Arduino Uno in Proteus.

**Extracted File:** [`Q2_practical_2_ultrasonic_distance_led.ino`](./Q2_practical_2_ultrasonic_distance_led.ino) (Original: `practical_2_ultrasonic_distance_led.ino`)

```cpp
// Slip 2:-
// Write a program to measure the distance using ultrasonic sensor and make LED blink using Arduino.
// Proteus Schematic Compatible: Trig = Pin 9, Echo = Pin 8, LED = Pin 13
const int trigPin = 9;
const int echoPin = 8;
const int ledPin = 13;

long duration;
float distance;

void setup() {
  Serial.begin(9600);
  pinMode(trigPin, OUTPUT);
  pinMode(echoPin, INPUT);
  pinMode(ledPin, OUTPUT);
  Serial.println("Ultrasonic Sensor Initialized");
}

void loop() {
  // Clear trig pin
  digitalWrite(trigPin, LOW);
  delayMicroseconds(2);

  // Send 10 microsecond pulse
  digitalWrite(trigPin, HIGH);
  delayMicroseconds(10);
  digitalWrite(trigPin, LOW);

  // Read echo pin (pulseIn returns travel time in microseconds)
  duration = pulseIn(echoPin, HIGH);

  // Calculate distance in cm
  distance = duration * 0.034 / 2;

  // Print distance to serial / Virtual Terminal
  Serial.print("Distance: ");
  Serial.print(distance);
  Serial.println(" cm");

  // Control LED based on distance
  if (distance < 50) {
    // Blink fast if object is close (< 50 cm)
    digitalWrite(ledPin, HIGH);
    delay(100);
    digitalWrite(ledPin, LOW);
    delay(100);
  } else if (distance < 100) {
    // Blink medium speed (50 to 100 cm)
    digitalWrite(ledPin, HIGH);
    delay(300);
    digitalWrite(ledPin, LOW);
    delay(300);
  } else {
    // Blink slow if object is far (>= 100 cm)
    digitalWrite(ledPin, HIGH);
    delay(1000);
    digitalWrite(ledPin, LOW);
    delay(1000);
  }
}
```

---

## Question 3: Detecting Vibration of an Object with Sensor

**Matching Slips:** Slip 3, Slip 14

**Question (3):**
> Q3. Write a program to detect mechanical vibration of an object using a vibration sensor (SW-420 / LogicState simulator) and actuate visual indicator alerts using Arduino Uno in Proteus.

**Extracted File:** [`Q3_practical_3_vibration_sensor.ino`](./Q3_practical_3_vibration_sensor.ino) (Original: `practical_3_vibration_sensor.ino`)

```cpp
// Slip 3:-
// Write a program to detects the vibration of an object with sensor using Arduino.
// Proteus Schematic: Pin 2 Input (LogicState/Switch), Pin 13 LED (also drives Pin 8 & 9)
const int vibrationPin = 2;
const int ledPin = 13;
int vibrationState = 0;

void setup() {
  Serial.begin(9600);
  pinMode(vibrationPin, INPUT);
  pinMode(ledPin, OUTPUT);
  pinMode(8, OUTPUT);
  pinMode(9, OUTPUT);
}

void loop() {
  vibrationState = digitalRead(vibrationPin);

  if (vibrationState == HIGH) {
    digitalWrite(ledPin, HIGH);
    digitalWrite(8, HIGH);
    digitalWrite(9, HIGH);
    Serial.println("Vibration detected!");
    delay(1000);
  } else {
    digitalWrite(ledPin, LOW);
    digitalWrite(8, LOW);
    digitalWrite(9, LOW);
    Serial.println("No vibration");
  }

  delay(100);
}
```

---

## Question 4: Sensing a Finger Placed on Board (Touch Sensor)

**Matching Slips:** Slip 4, Slip 15

**Question (4):**
> Q4. Write a program to sense finger contact when placed on the board using a capacitive touch sensor (TTP223 / LogicState simulator) and trigger indicator feedback using Arduino Uno in Proteus.

**Extracted File:** [`Q4_practical_4_finger_touch_sensor.ino`](./Q4_practical_4_finger_touch_sensor.ino) (Original: `practical_4_finger_touch_sensor.ino`)

```cpp
// Slip 4:-
// Write a program to sense a finger when it is placed on the board Arduino.
// Proteus Schematic: Pin 2 Input (Touch Sensor/LogicState), Pin 13 LED (also drives Pin 8 & 9)
const int touchPin = 2;
const int ledPin = 13;
int touchState = 0;

void setup() {
  Serial.begin(9600);
  pinMode(touchPin, INPUT);
  pinMode(ledPin, OUTPUT);
  pinMode(8, OUTPUT);
  pinMode(9, OUTPUT);
}

void loop() {
  touchState = digitalRead(touchPin);

  if (touchState == HIGH) {
    digitalWrite(ledPin, HIGH);
    digitalWrite(8, HIGH);
    digitalWrite(9, HIGH);
    Serial.println("Finger detected!");
  } else {
    digitalWrite(ledPin, LOW);
    digitalWrite(8, LOW);
    digitalWrite(9, LOW);
    Serial.println("No finger");
  }

  delay(100);
}
```

---

## Question 5: Connect with Available Wi-Fi using Arduino

**Matching Slips:** Slip 5, Slip 16

**Question (5):**
> Q5. Write a program to establish an automated wireless station connection between a NodeMCU / ESP8266 board and a target Wi-Fi access point, obtaining a DHCP local IP address and handling automated reconnection using Arduino.

**Extracted File:** [`Q5_practical_5_wifi_connect.ino`](./Q5_practical_5_wifi_connect.ino) (Original: `practical_5_wifi_connect.ino`)

```cpp
// Slip 5:-
// Write a program to connect with the available Wi-Fi using Arduino
#include <ESP8266WiFi.h>

const char* ssid = "Your_WiFi_SSID";
const char* password = "Your_WiFi_Password";

void setup() {
  Serial.begin(115200);
  delay(1000);

  Serial.println();
  Serial.print("Connecting to ");
  Serial.println(ssid);

  WiFi.begin(ssid, password);

  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }

  Serial.println();
  Serial.println("WiFi connected!");
  Serial.print("IP address: ");
  Serial.println(WiFi.localIP());
}

void loop() {
  if (WiFi.status() == WL_CONNECTED) {
    Serial.println("WiFi connected - All good");
  } else {
    Serial.println("WiFi disconnected - Trying to reconnect");
    WiFi.reconnect();
  }

  delay(5000);
}
```

---

## Question 6: Temperature Notification using DHT11 Sensor

**Matching Slips:** Slip 6, Slip 17

**Question (6):**
> Q6. Write a program to monitor ambient temperature using a DHT11 sensor and trigger differentiated audio-visual notifications (Buzzer and LED alerts) for high, low, and normal temperature levels using Arduino Uno in Proteus.

**Extracted File:** [`Q6_practical_6_dht11_temperature.ino`](./Q6_practical_6_dht11_temperature.ino) (Original: `practical_6_dht11_temperature.ino`)

```cpp
// Slip 6:-
// Write a program to get temperature notification using Arduino.
#include <DHT.h>

#define DHT_PIN 2
#define DHT_TYPE DHT11
#define BUZZER_PIN 8
#define LED_PIN 13

DHT dht(DHT_PIN, DHT_TYPE);
float temperature;

void setup() {
  Serial.begin(9600);
  dht.begin();
  pinMode(BUZZER_PIN, OUTPUT);
  pinMode(LED_PIN, OUTPUT);
  digitalWrite(LED_PIN, LOW);
  noTone(BUZZER_PIN);
  Serial.println("DHT11 Temperature Monitoring System");
}

void loop() {
  temperature = dht.readTemperature();

  if (isnan(temperature)) {
    Serial.println("Failed to read temperature!");
    digitalWrite(LED_PIN, LOW);
    noTone(BUZZER_PIN);
    delay(2000);
    return;
  }

  Serial.print("Temperature: ");
  Serial.print(temperature);
  Serial.println(" C");

  if (temperature > 30) {
    Serial.println("ALERT: Temperature too HIGH!");
    digitalWrite(LED_PIN, HIGH);
    tone(BUZZER_PIN, 1000, 1000);
  } else if (temperature < 15) {
    Serial.println("ALERT: Temperature too LOW!");
    digitalWrite(LED_PIN, HIGH);
    tone(BUZZER_PIN, 500, 1000);
  } else {
    Serial.println("Temperature is NORMAL");
    digitalWrite(LED_PIN, LOW);
    noTone(BUZZER_PIN);
  }

  delay(2000);
}
```

---

## Question 7: LDR to Vary Light Intensity of LED using Arduino

**Matching Slips:** Slip 7, Slip 18

**Question (7):**
> Q7. Write a program for an LDR (Light Dependent Resistor) to vary the light intensity (brightness) of an LED using Pulse Width Modulation (PWM) with Arduino Uno in Proteus.

**Extracted File:** [`Q7_practical_7_ldr_light_intensity.ino`](./Q7_practical_7_ldr_light_intensity.ino) (Original: `practical_7_ldr_light_intensity.ino`)

```cpp
// Slip 7:-
// Write a program for LDR to vary the light intensity of LED using Arduino.
// Proteus Schematic (LDR.pdsprj): LDR on A0, LED on Pin 13 (also PWM on Pin 9)
const int ldrPin = A0;
const int ledPin = 13;
int ldrValue = 0;
int ledBrightness = 0;

void setup() {
  Serial.begin(9600);
  pinMode(ledPin, OUTPUT);
  pinMode(9, OUTPUT);
}

void loop() {
  ldrValue = analogRead(ldrPin);
  ledBrightness = map(ldrValue, 0, 1023, 255, 0);

  // Output PWM to Pin 9
  analogWrite(9, ledBrightness);

  // In Proteus LDR.pdsprj, LED is wired to Pin 13 (digital):
  if (ledBrightness > 128 || ldrValue < 500) {
    digitalWrite(ledPin, HIGH);
  } else {
    digitalWrite(ledPin, LOW);
  }

  Serial.print("LDR Value: ");
  Serial.print(ldrValue);
  Serial.print(" | LED Brightness: ");
  Serial.println(ledBrightness);

  delay(100);
}
```

---

## Question 8: Linux Terminal Commands on Raspberry Pi

**Matching Slips:** Slip 8, Slip 19

**Question (8):**
> Q8. Boot a Raspberry Pi system, open the command terminal window (GNU Bash Shell), and systematically execute 20 fundamental Linux commands covering file navigation, directory manipulation, text viewing, process management, task scheduling, permissions, and network diagnostics.

**Extracted File:** [`Q8_practical_8_linux_commands.sh`](./Q8_practical_8_linux_commands.sh) (Original: `practical_8_linux_commands.sh`)

```bash
#!/bin/bash
# Slip 8:-
# Start Raspberry Pi and execute various Linux commands in command terminal window:
# ls, cd, touch, mv, rm, man, mkdir, rmdir, tar, gzip, cat, more, less, ps, sudo, cron, chown, chgrp, pingetc.

# 1. ls - List directory contents
ls
ls -l
ls -a
ls -la

# 2. cd - Change directory
cd /home/pi
cd Documents
cd ..
cd ~

# 3. touch - Create empty file
touch myfile.txt
touch file1.txt file2.txt file3.txt

# 4. mv - Move or rename files
mv myfile.txt newfile.txt
mv file1.txt /home/pi/Documents/

# 5. rm - Remove files
rm myfile.txt
rm -r myfolder/
rm -f filename

# 6. man - Manual pages
man ls
man cd
man mkdir

# 7. mkdir - Create directory
mkdir myfolder
mkdir -p parent/child/grandchild

# 8. rmdir - Remove empty directory
rmdir emptyfolder

# 9. tar - Archive files
tar -cvf archive.tar file1.txt file2.txt
tar -xvf archive.tar
tar -czvf archive.tar.gz folder/

# 10. gzip - Compress files
gzip filename.txt
gzip -d filename.txt.gz

# 11. cat - Display file content
cat myfile.txt
cat file1.txt file2.txt

# 12. more - View file page by page
more longfile.txt

# 13. less - Better file viewer
less longfile.txt

# 14. ps - Process status
ps
ps aux
ps -ef | grep python

# 15. sudo - Execute as superuser
sudo apt update
sudo nano /etc/hosts
sudo reboot

# 16. cron - Schedule tasks
# crontab -e
# * * * * * /home/pi/myscript.sh

# 17. chown - Change file owner
sudo chown pi:pi myfile.txt
sudo chown -R pi:pi myfolder/

# 18. chgrp - Change group ownership
sudo chgrp users myfile.txt

# 19. ping - Test network connectivity
ping google.com
ping -c 4 8.8.8.8

# 20. Additional useful commands
pwd
whoami
df -h
free -h
top
```

---

## Question 9: Python Programs on Raspberry Pi (Interactive Menu)

**Matching Slips:** Slip 9, Slip 20

**Question (9):**
> Q9. Write, execute, and analyze an interactive menu-driven Python program on Raspberry Pi to perform:
> a) Read name and print Hello greeting message with name
> b) Read two numbers and print their sum, difference, product, and division
> c) Compute word and character count (with and without whitespace) of a given string
> d) Compute area of geometric shapes (rectangle, triangle, circle) reading dimensional parameters from standard input.

**Extracted File:** [`Q9_practical_9_python_menu.py`](./Q9_practical_9_python_menu.py) (Original: `practical_9_python_menu.py`)

```python
# Slip 9 :-
# Write python programs on Pi :
# a) Read your name and print Hello message with name
# b) Read two numbers and print their sum, difference, product and division.
# c) Word and character count of a given string.
# d) Area of a given shape (rectangle, triangle and circle) reading shape and appropriate values from standard input.

# Combined program with menu
import math

def hello_name():
    name = input("\nEnter your name: ")
    print(f"Hello {name}! Nice to meet you.")

def calculator():
    num1 = float(input("\nEnter first number: "))
    num2 = float(input("Enter second number: "))

    print(f"\nSum: {num1} + {num2} = {num1 + num2}")
    print(f"Difference: {num1} - {num2} = {num1 - num2}")
    print(f"Product: {num1} * {num2} = {num1 * num2}")

    if num2 != 0:
        print(f"Division: {num1} / {num2} = {num1 / num2:.2f}")
    else:
        print("Division: Cannot divide by zero!")

def word_character_count():
    text = input("\nEnter a string: ")
    print(f"\nOriginal string: '{text}'")
    print(f"Character count (with spaces): {len(text)}")
    print(f"Character count (without spaces): {len(text.replace(' ', ''))}")
    print(f"Word count: {len(text.split())}")

def area_calculator():
    print("\n1. Rectangle\n2. Triangle\n3. Circle")
    choice = input("Choose shape (1/2/3): ")

    if choice == '1':
        l = float(input("Enter length: "))
        w = float(input("Enter width: "))
        print(f"Area of rectangle: {l * w:.2f}")

    elif choice == '2':
        b = float(input("Enter base: "))
        h = float(input("Enter height: "))
        print(f"Area of triangle: {0.5 * b * h:.2f}")

    elif choice == '3':
        r = float(input("Enter radius: "))
        print(f"Area of circle: {math.pi * r ** 2:.2f}")

    else:
        print("Invalid choice!")

# Main menu
while True:
    print("\n" + "="*40)
    print("PYTHON PROGRAMS MENU")
    print("="*40)
    print("1. Hello Name")
    print("2. Calculator")
    print("3. Word & Character Counter")
    print("4. Area Calculator")
    print("5. Exit")

    choice = input("\nEnter your choice (1-5): ")

    if choice == '1':
        hello_name()
    elif choice == '2':
        calculator()
    elif choice == '3':
        word_character_count()
    elif choice == '4':
        area_calculator()
    elif choice == '5':
        print("Goodbye!")
        break
    else:
        print("Invalid choice! Please try again.")
```

---

## Question 10: Advanced Python Programs on Raspberry Pi

**Matching Slips:** Slip 10

**Question (10):**
> Q10. Write, execute, and analyze an interactive Python program on Raspberry Pi to perform:
> a) Print a name 'n' times, where name and n are read from standard input, using for and while loops
> b) Handle Divided-by-Zero and non-numeric value exceptions gracefully using try...except
> c) Print the current system time 10 times with an interval delay of 10 seconds
> d) Read a file line by line and print the word count of each line.

**Extracted File:** [`Q10_practical_10_python_programs.py`](./Q10_practical_10_python_programs.py) (Original: `practical_10_python_programs.py`)

```python
# Slip 10:-
# Write python programs on Pi like:
# a) Print a name 'n' times, where name and n are read from standard input, using for and while loops.
# b) Handle Divided by Zero Exception.
# c) Print current time for 10 times with an interval of 10seconds.
# d) Read a file line by line and print the word count of each line

# All in one Python program

import time
from datetime import datetime

def print_name_times():
    print("\n=== Print Name 'n' Times ===")
    name = input("Enter name: ")
    n = int(input("Enter n: "))

    print("Using for loop:")
    for i in range(n):
        print(name)

    print("Using while loop:")
    count = 0
    while count < n:
        print(name)
        count += 1

def handle_division():
    print("\n=== Division with Exception Handling ===")
    try:
        num1 = float(input("Enter numerator: "))
        num2 = float(input("Enter denominator: "))
        result = num1 / num2
        print(f"Result: {result}")
    except ZeroDivisionError:
        print("Error: Cannot divide by zero!")
    except ValueError:
        print("Error: Please enter valid numbers!")

def print_current_time():
    print("\n=== Current Time (10 times with 10s interval) ===")
    for i in range(10):
        current_time = datetime.now().strftime("%H:%M:%S")
        print(f"Time {i+1}: {current_time}")
        time.sleep(10)

def file_word_count():
    print("\n=== File Word Count ===")
    filename = input("Enter filename: ")

    try:
        with open(filename, 'r', encoding='utf-8') as file:
            line_number = 1
            for line in file:
                words = line.split()
                print(f"Line {line_number}: {len(words)} words")
                line_number += 1
    except FileNotFoundError:
        print("Error: File not found!")
    except Exception as e:
        print(f"Error: {e}")

# Main menu
while True:
    print("\n" + "="*50)
    print("PYTHON PROGRAMS MENU")
    print("="*50)
    print("1. Print Name 'n' Times")
    print("2. Division with Exception Handling")
    print("3. Print Current Time")
    print("4. File Word Count")
    print("5. Exit")

    choice = input("\nEnter your choice (1-5): ")

    if choice == '1':
        print_name_times()
    elif choice == '2':
        handle_division()
    elif choice == '3':
        print_current_time()
    elif choice == '4':
        file_word_count()
    elif choice == '5':
        print("Goodbye!")
        break
    else:
        print("Invalid choice! Please try again.")
```

---

## Question 11: Raspberry Pi GPIO Hardware Control using Python

**Matching Slips:** Slip 11

**Question (11):**
> Q11. Run Python programs on Raspberry Pi to perform hardware GPIO interfacing:
> a) Light an LED through a Python program
> b) Get input from two switches and switch on corresponding LEDs
> c) Flash an LED at a given ON time and OFF time cycle, where the two times are taken from a file (times.txt).

**Extracted File:** [`Q11_practical_11_raspberry_pi_gpio.py`](./Q11_practical_11_raspberry_pi_gpio.py) (Original: `practical_11_raspberry_pi_gpio.py`)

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
