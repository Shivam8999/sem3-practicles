# Slip 16 — IoT Practical Solution (Practical 5: Connect with Available Wi-Fi using Arduino)

## Question

**Slip 16 (`CS-604-MJP` — Page 16, Q.2):**
> Q.2 Write a program to connect with the available Wi-Fi using Arduino. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 5):**
> Q5. Write a program to establish an automated wireless station connection between a NodeMCU / ESP8266 board and a target Wi-Fi access point, obtaining a DHCP local IP address and handling automated reconnection using Arduino.

---

## Answer

### 1. Aim
To write a program to establish an automated wireless station connection between a NodeMCU / ESP8266 board and a target Wi-Fi access point, obtaining a DHCP local IP address and handling automated reconnection using Arduino.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - Configured with ESP8266 core package.
- ESP8266WiFi Library - For 802.11 Wi-Fi station stack and connection management.
- Virtual Terminal / Serial Monitor - For monitoring handshake, connection progress, and assigned IP at 115200 baud.

### 3. Hardware / Component / Architecture Specification

| Component Name | Specification / Keyword | Quantity | Description |
|---|---|---|---|
| Wi-Fi SoC Board | NodeMCU ESP8266 (ESP-12E) | 1 | 32-bit Tensilica L106 Wi-Fi Core |
| Serial Monitor / Terminal | VIRTUAL TERMINAL | 1 | UART Logging at 115200 baud |
| Wireless Router / AP | IEEE 802.11 b/g/n (WPA2-PSK) | 1 | Target 2.4 GHz Access Point |
| USB Interface Cable | Micro-USB to Type-A | 1 | Power supply & firmware flashing |

### 4. Procedure / Steps
1. Open Arduino IDE and load `practical_5_wifi_connect.ino`.
2. Set the network credentials in the sketch: `const char* ssid` and `const char* password`.
3. Inside `setup()`, start hardware UART at 115200 baud and call `WiFi.begin(ssid, password)`.
4. Poll connection status using `while (WiFi.status() != WL_CONNECTED)` with 500 ms delay intervals printing `'.'` to display progress.
5. Upon successful association, print `'WiFi connected!'` and output the assigned local IP via `WiFi.localIP()`.
6. Inside `loop()`, monitor link continuity: if connection is interrupted, call `WiFi.reconnect()` to re-establish link automatically.

### 5. Program Code (`practical_5_wifi_connect.ino`)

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

### 6. Expected Output

```text
Connecting to Campus_WiFi_Faculty
......
WiFi connected!
IP address: 192.168.1.105

WiFi connected - All good
WiFi connected - All good
WiFi connected - All good
```

### 7. Result

The Wi-Fi connection program was successfully compiled and executed on NodeMCU ESP8266. The microcontroller established an authenticated association with the wireless network, received an IP address, and maintained continuous link connectivity.
