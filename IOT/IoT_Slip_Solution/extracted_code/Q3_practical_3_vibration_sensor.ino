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
