# Slip 14 — IoT Practical Solution (Practical 3: Detecting Vibration of an Object with Sensor)

## Question

**Slip 14 (`CS-604-MJP` — Page 14, Q.2):**
> Q.2 Write a program to detects the vibration of an object with sensor using Arduino. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 3):**
> Q3. Write a program to detect mechanical vibration of an object using a vibration sensor (SW-420 / LogicState simulator) and actuate visual indicator alerts using Arduino Uno in Proteus.

---

## Answer

### 1. Aim
To write a program to detect the mechanical vibration of an object using a vibration sensor (SW-420 / LogicState simulator) and actuate visual indicator alerts using Arduino Uno in Proteus.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - For writing and compiling Arduino C++ sketch.
- Proteus Design Suite (v8.x Professional) - For schematic wiring, interactive logic toggling, and circuit simulation.

### 3. Hardware / Component / Architecture Specification

| Component Name | Proteus Library Keyword | Quantity | Pin Connections |
|---|---|---|---|
| Arduino Uno | ARDUINO UNO R3 | 1 | Core Microcontroller |
| Vibration Sensor Simulator | LOGICSTATE / SW-SPST | 1 | Signal Pin -> Arduino Pin 2 |
| Alert LED | LED-RED | 1 | Anode -> Arduino Pin 13 |
| Current Limiting Resistor | RES (330Ω) | 1 | Cathode -> Resistor -> Ground |
| Virtual Terminal | VIRTUAL TERMINAL | 1 | Terminal RXD -> Arduino Pin 1 (TX) |
| Ground Terminal | GROUND | 1 | Circuit Common Ground |

### 4. Procedure / Steps
1. Place ARDUINO UNO R3, LOGICSTATE switch, LED-RED, and 330Ω resistor on the schematic canvas.
2. Connect LOGICSTATE to Arduino Pin 2, and wire Pin 13 through LED-RED and resistor to Ground.
3. Connect Arduino Pin 1 (TX) to Virtual Terminal RXD.
4. In Arduino IDE, open `practical_3_vibration_sensor.ino`, export compiled binary, and load `.hex` into Arduino Uno in Proteus.
5. Start simulation. Toggle LOGICSTATE to 1 to simulate mechanical vibration (LED lights ON, serial prints 'Vibration detected!'). Toggle to 0 to simulate rest state (LED OFF, serial prints 'No vibration').

### 5. Program Code (`practical_3_vibration_sensor.ino`)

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

### 6. Expected Output

```text
No vibration
No vibration
No vibration
Vibration detected!
Vibration detected!
No vibration
No vibration
```

### 7. Result

The object vibration detection system was successfully simulated and analyzed using Arduino Uno in Proteus. Mechanical disturbance events were reliably digitized, driving real-time serial telemetry and indicator LED alarms.
