# Slip 13 — IoT Practical Solution (Practical 2: Distance Measurement using Ultrasonic Sensor & LED Blink)

## Question

**Slip 13 (`CS-604-MJP` — Page 13, Q.2):**
> Q.2 Write a program to measure the distance using ultrasonic sensor and make LED blink using Arduino. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 2):**
> Q2. Write a program to measure distance using an HC-SR04 ultrasonic sensor and dynamically modulate the blinking rate of an alert LED based on target proximity using Arduino Uno in Proteus.

---

## Answer

### 1. Aim
To write a program to measure distance using an HC-SR04 ultrasonic sensor and dynamically modulate the blinking rate of an alert LED based on target proximity using Arduino Uno in Proteus.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - For compiling sketch and exporting binary (.hex).
- Proteus Design Suite (v8.x Professional) - Circuit simulation canvas with HC-SR04 ultrasonic sensor model library.

### 3. Hardware / Component / Architecture Specification

| Component Name | Proteus Library Keyword | Quantity | Pin Connections |
|---|---|---|---|
| Arduino Uno | ARDUINO UNO R3 | 1 | Microcontroller Core |
| Ultrasonic Transceiver | ULTRASONIC SENSOR (HC-SR04) | 1 | Trig -> Pin 9, Echo -> Pin 8 |
| Distance Simulation Pot | POT-HG | 1 | Wiper -> Test Pin, Outer -> +5V/GND |
| Alert Indicator LED | LED-RED | 1 | Anode -> Pin 13, Cathode -> Resistor |
| Current Limiting Resistor | RES (330Ω) | 1 | In series between LED & Ground |
| Virtual Terminal | VIRTUAL TERMINAL | 1 | RXD -> Arduino Pin 1 (TX) |

### 4. Procedure / Steps
1. Place ARDUINO UNO R3, HC-SR04, POT-HG, LED-RED, and 330Ω resistor on the Proteus schematic canvas.
2. Connect HC-SR04 Trig to Pin 9, Echo to Pin 8, and Test Pin to potentiometer wiper.
3. Wire Arduino Pin 13 through LED-RED and 330Ω resistor to Ground.
4. Connect Arduino Pin 1 (TX) to Virtual Terminal RXD.
5. In Arduino IDE, open `practical_2_ultrasonic_distance_led.ino` and compile to generate `.hex` binary.
6. Load the `.hex` binary into the Arduino Uno component in Proteus and attach `UltraSonicTEP.HEX` to the sensor model.
7. Run simulation. Adjust the potentiometer to vary distance and observe proportional LED blinking frequencies (Fast @ <50cm, Medium @ 50-100cm, Slow @ >=100cm).

### 5. Program Code (`practical_2_ultrasonic_distance_led.ino`)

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

### 6. Expected Output

```text
Ultrasonic Sensor Initialized
Distance: 154.20 cm
Distance: 112.50 cm
Distance: 86.40 cm
Distance: 64.10 cm
Distance: 38.70 cm
Distance: 18.20 cm
Distance: 8.50 cm
```

### 7. Result

The ultrasonic distance measurement system with proximity-controlled LED blinking was successfully designed, simulated, and verified in Proteus. The Arduino accurately converted acoustic echo travel time into metric distance and dynamically governed the visual alert frequency.
