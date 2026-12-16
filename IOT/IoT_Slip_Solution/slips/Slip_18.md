# Slip 18 — IoT Practical Solution (Practical 7: LDR to Vary Light Intensity of LED using Arduino)

## Question

**Slip 18 (`CS-604-MJP` — Page 18, Q.2):**
> Q.2 Write a program for LDR to vary the light intensity of LED using Arduino. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 7):**
> Q7. Write a program for an LDR (Light Dependent Resistor) to vary the light intensity (brightness) of an LED using Pulse Width Modulation (PWM) with Arduino Uno in Proteus.

---

## Answer

### 1. Aim
To write a program for an LDR (Light Dependent Resistor) to vary the light intensity (brightness) of an LED using Pulse Width Modulation (PWM) with Arduino Uno in Proteus.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - For sketch compilation and binary generation.
- Proteus Design Suite (v8.x Professional) - For analog sensor voltage simulation and PWM output inspection.

### 3. Hardware / Component / Architecture Specification

| Component Name | Proteus Library Keyword | Quantity | Pin Connections |
|---|---|---|---|
| Arduino Uno | ARDUINO UNO R3 | 1 | Main Controller Unit |
| Light Dependent Resistor | TORCH_LDR / LDR | 1 | Terminal 1 -> +5V, Terminal 2 -> Pin A0 |
| Voltage Divider Resistor | RES (10kΩ) | 1 | Connected between Pin A0 & Ground |
| PWM Indicator LED | LED-RED | 1 | Anode -> Digital Pin 9 (PWM) |
| Threshold Indicator LED | LED-GREEN | 1 | Anode -> Digital Pin 13 |
| Current Limiting Resistors | RES (330Ω) | 2 | In series with LEDs to Ground |
| Virtual Terminal | VIRTUAL TERMINAL | 1 | RXD -> Arduino Pin 1 (TX) |

### 4. Procedure / Steps
1. Assemble voltage divider in Proteus: TORCH_LDR between +5V and Pin A0, 10kΩ resistor between Pin A0 and Ground.
2. Connect Arduino PWM Pin 9 through 330Ω resistor to LED-RED Anode, and Pin 13 to LED-GREEN.
3. Connect Virtual Terminal RXD to Arduino Pin 1 (TX).
4. In Arduino IDE, open `practical_7_ldr_light_intensity.ino`. The sketch reads `analogRead(A0)`, maps the value (0-1023) to inverse PWM duty cycle (255-0) via `map(ldrValue, 0, 1023, 255, 0)`, and writes to Pin 9 via `analogWrite()`.
5. Export compiled binary (`.hex`) and load into ARDUINO UNO R3 in Proteus.
6. Start simulation. Vary the torch distance on the TORCH_LDR model: observe inverse modulation of LED brightness and duty cycle telemetry in the Virtual Terminal.

### 5. Program Code (`practical_7_ldr_light_intensity.ino`)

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

### 6. Expected Output

```text
LDR Value: 920 | LED Brightness: 25
LDR Value: 750 | LED Brightness: 68
LDR Value: 512 | LED Brightness: 127
LDR Value: 320 | LED Brightness: 175
LDR Value: 120 | LED Brightness: 225
LDR Value: 40 | LED Brightness: 245
```

### 7. Result

The LDR light sensing and PWM intensity variation program was successfully simulated and verified in Proteus. The Arduino effectively digitized ambient light levels and inversely modulated the LED duty cycle, creating an automated adaptive illumination system.
