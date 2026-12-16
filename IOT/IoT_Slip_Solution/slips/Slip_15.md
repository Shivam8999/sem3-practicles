# Slip 15 — IoT Practical Solution (Practical 4: Sensing a Finger Placed on Board (Touch Sensor))

## Question

**Slip 15 (`CS-604-MJP` — Page 15, Q.2):**
> Q.2 Write a program to sense a finger when it is placed on the board Arduino. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 4):**
> Q4. Write a program to sense finger contact when placed on the board using a capacitive touch sensor (TTP223 / LogicState simulator) and trigger indicator feedback using Arduino Uno in Proteus.

---

## Answer

### 1. Aim
To write a program to sense a finger contact when placed on the board using a capacitive touch sensor (TTP223 / LogicState simulator) and trigger indicator feedback using Arduino Uno in Proteus.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - For sketch development and binary export.
- Proteus Design Suite (v8.x Professional) - For capacitive touch circuit schematic capture and logic simulation.

### 3. Hardware / Component / Architecture Specification

| Component Name | Proteus Library Keyword | Quantity | Pin Connections |
|---|---|---|---|
| Arduino Uno | ARDUINO UNO R3 | 1 | Main Controller Unit |
| Capacitive Touch Simulator | LOGICSTATE / BUTTON | 1 | Touch Signal -> Arduino Pin 2 |
| Touch Indicator LED | LED-RED | 1 | Anode -> Arduino Pin 13 |
| Current Limiting Resistor | RES (330Ω) | 1 | Cathode -> Resistor -> Ground |
| Virtual Terminal | VIRTUAL TERMINAL | 1 | Terminal RXD -> Arduino Pin 1 (TX) |
| Ground Terminal | GROUND | 1 | Common System Ground |

### 4. Procedure / Steps
1. Place ARDUINO UNO R3, LOGICSTATE, LED-RED, and 330Ω resistor in Proteus ISIS.
2. Connect LOGICSTATE to Arduino Pin 2, and wire Pin 13 through LED-RED and resistor to Ground.
3. Connect Arduino Pin 1 (TX) to Virtual Terminal RXD.
4. In Arduino IDE, open `practical_4_finger_touch_sensor.ino`, export `.hex` binary, and assign to Arduino Uno in Proteus.
5. Run simulation. Click LOGICSTATE: 1 simulates a finger placed on the board (LED turns ON, prints 'Finger detected!'), while 0 simulates finger removed (LED turns OFF, prints 'No finger').

### 5. Program Code (`practical_4_finger_touch_sensor.ino`)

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

### 6. Expected Output

```text
No finger
No finger
Finger detected!
Finger detected!
Finger detected!
No finger
No finger
```

### 7. Result

The finger touch sensing system using a capacitive touch simulator was successfully verified in Proteus. The Arduino digital input subsystem accurately registered finger presence and actuated the alert LED with instantaneous response.
