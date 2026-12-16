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
