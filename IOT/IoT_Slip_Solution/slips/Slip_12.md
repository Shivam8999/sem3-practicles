# Slip 12 — IoT Practical Solution (Practical 1: WiFi Network Scanner using Arduino / ESP8266)

## Question

**Slip 12 (`CS-604-MJP` — Page 12, Q.2):**
> Q.2 Write a program to sense the available networks using Arduino [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 1):**
> Q1. Write a program to sense and scan the available Wi-Fi networks in the vicinity using NodeMCU ESP8266.

---

## Answer

### 1. Aim
To write a program to sense and scan the available Wi-Fi networks in the vicinity, displaying the network SSID, received signal strength indicator (RSSI in dBm), operating channel, and encryption protocol type using NodeMCU / ESP8266 and Arduino IDE.

### 2. Software Requirements
- Arduino IDE (v1.8.x or v2.x) - Configured with ESP8266 Board Package by ESP8266 Community.
- ESP8266WiFi Library - Core embedded library providing low-level IEEE 802.11 b/g/n station and scanning drivers.
- Proteus Design Suite (v8.x Professional) / Serial Monitor - For UART data transmission visualization at 115200 bps.

### 3. Hardware / Component / Architecture Specification

| Component Name | Specification / Proteus Keyword | Quantity | Connection Pin |
|---|---|---|---|
| Wi-Fi Microcontroller | NodeMCU ESP8266 / ESP-12E Module | 1 | Self-contained SoC |
| Serial Monitor / Virtual Terminal | VIRTUAL TERMINAL | 1 | TX -> Pin D4/TX, RX -> Pin D3/RX |
| Power Source | Micro-USB 5V / VBUS | 1 | VIN & GND Pins |
| Ambient Wi-Fi Networks | IEEE 802.11 b/g/n (2.4 GHz) | Multi | Over-the-Air Wireless |

### 4. Procedure / Steps
1. Open Arduino IDE and configure board profile as 'NodeMCU 1.0 (ESP-12E Module)'.
2. Import the scanner code from `practical_1_wifi_scanner.ino` and include the `<ESP8266WiFi.h>` header.
3. Inside `setup()`, initialize hardware UART at 115200 baud, set station mode using `WiFi.mode(WIFI_STA)`, and disconnect existing AP links with `WiFi.disconnect()`.
4. Inside `loop()`, call `WiFi.scanNetworks()` to scan all 14 RF channels in the 2.4 GHz band and obtain count of active APs.
5. Loop through each detected access point: extract SSID, RSSI (signal strength in dBm), channel number, and encryption type.
6. Set a periodic sampling delay of 10 seconds before the subsequent scan cycle.
7. Upload firmware to NodeMCU or run simulation in Proteus. Observe real-time AP listings in Virtual Terminal.

### 5. Program Code (`practical_1_wifi_scanner.ino`)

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

### 6. Expected Output

```text
WiFi Network Scanner
====================

Scanning for networks...
Found 4 networks:
-------------------
1: Campus_WiFi_Faculty (-58 dBm) [WPA2-PSK] Channel: 1
2: SPPU_CS_Lab_5G_Ext (-67 dBm) [WPA2-PSK] Channel: 6
3: IoT_Sensor_Gateway (-74 dBm) [WPA/WPA2-PSK] Channel: 11
4: Pune_Smart_City_Free (-83 dBm) [Open] Channel: 6
-------------------
```

### 7. Result

The Wi-Fi network sensing system was successfully implemented and verified using NodeMCU ESP8266. Surrounding wireless access points were accurately detected in real time, with their operational parameters (SSID, RSSI, channel, and encryption) outputted cleanly to the serial terminal.
