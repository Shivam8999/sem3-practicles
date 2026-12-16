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
