# Slip 17 — IoT Practical Solution (Practical 6: Temperature Notification using DHT11 Sensor)

## Question

**Slip 17 (`CS-604-MJP` — Page 17, Q.2):**
> Q.2 Write a program to get temperature notification using Arduino. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 6):**
> Q6. Write a program to monitor ambient temperature using a DHT11 sensor and trigger differentiated audio-visual notifications (Buzzer and LED alerts) for high, low, and normal temperature levels using Arduino Uno in Proteus.

---

## Answer

### 1. Aim
To write a program to monitor ambient temperature using a DHT11 sensor and trigger differentiated audio-visual notifications (Buzzer and LED alerts) for high, low, and normal temperature levels using Arduino Uno in Proteus.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - Configured with Adafruit DHT sensor library and Unified Sensor driver.
- Proteus Design Suite (v8.x Professional) - With DHT11 Proteus model library installed.

### 3. Hardware / Component / Architecture Specification

| Component Name | Proteus Library Keyword | Quantity | Pin Connections |
|---|---|---|---|
| Arduino Uno | ARDUINO UNO R3 | 1 | Main Controller Unit |
| Temperature & Humidity Sensor | DHT11 | 1 | DATA -> Pin 2, VCC -> +5V, GND -> GND |
| Alert Buzzer | BUZZER / SOUNDER | 1 | Positive -> Pin 8, Negative -> GND |
| Alert LED | LED-RED | 1 | Anode -> Pin 13, Cathode -> Resistor |
| Current Limiting Resistor | RES (330Ω) | 1 | In series with LED to Ground |
| Virtual Terminal | VIRTUAL TERMINAL | 1 | RXD -> Arduino Pin 1 (TX) |

### 4. Procedure / Steps
1. Place ARDUINO UNO R3, DHT11, LED-RED, BUZZER, 330Ω resistor, and Virtual Terminal on the schematic canvas.
2. Connect DHT11 DATA to Arduino Pin 2, Buzzer to Pin 8, and LED-RED to Pin 13 through resistor to Ground.
3. Connect Arduino Pin 1 (TX) to Virtual Terminal RXD.
4. In Arduino IDE, open `practical_6_dht11_temperature.ino`. Ensure Adafruit DHT library is installed. Export compiled binary (`.hex`).
5. Load the exported `.hex` file into ARDUINO UNO R3 in Proteus.
6. Start simulation. Use interactive arrows on the DHT11 model to adjust temperature: >30°C activates High Temp Alert (LED ON, 1000 Hz Buzzer tone), <15°C activates Low Temp Alert (LED ON, 500 Hz Buzzer tone), and 15°C-30°C displays Normal Temperature (LED OFF, Buzzer silent).

### 5. Program Code (`practical_6_dht11_temperature.ino`)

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

### 6. Expected Output

```text
DHT11 Temperature Monitoring System
Temperature: 24.00 C
Temperature is NORMAL

Temperature: 34.50 C
ALERT: Temperature too HIGH!

Temperature: 12.00 C
ALERT: Temperature too LOW!

Temperature: 22.00 C
Temperature is NORMAL
```

### 7. Result

The temperature notification system using DHT11 was successfully designed, simulated, and verified in Proteus. Thermal threshold deviations reliably triggered corresponding audio frequencies and visual alert signals.
