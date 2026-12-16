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
