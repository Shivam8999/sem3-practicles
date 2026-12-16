// Slip 2:-
// Write a program to measure the distance using ultrasonic sensor and make LED blink using Arduino.
// Proteus Schematic Compatible: Trig = Pin 9, Echo = Pin 8, LED = Pin 13
const int trigPin = 9;
const int echoPin = 8;
const int ledPin = 13;

long duration;
float distance;

void setup() {
  Serial.begin(9600);
  pinMode(trigPin, OUTPUT);
  pinMode(echoPin, INPUT);
  pinMode(ledPin, OUTPUT);
  Serial.println("Ultrasonic Sensor Initialized");
}

void loop() {
  // Clear trig pin
  digitalWrite(trigPin, LOW);
  delayMicroseconds(2);

  // Send 10 microsecond pulse
  digitalWrite(trigPin, HIGH);
  delayMicroseconds(10);
  digitalWrite(trigPin, LOW);

  // Read echo pin (pulseIn returns travel time in microseconds)
  duration = pulseIn(echoPin, HIGH);

  // Calculate distance in cm
  distance = duration * 0.034 / 2;

  // Print distance to serial / Virtual Terminal
  Serial.print("Distance: ");
  Serial.print(distance);
  Serial.println(" cm");

  // Control LED based on distance
  if (distance < 50) {
    // Blink fast if object is close (< 50 cm)
    digitalWrite(ledPin, HIGH);
    delay(100);
    digitalWrite(ledPin, LOW);
    delay(100);
  } else if (distance < 100) {
    // Blink medium speed (50 to 100 cm)
    digitalWrite(ledPin, HIGH);
    delay(300);
    digitalWrite(ledPin, LOW);
    delay(300);
  } else {
    // Blink slow if object is far (>= 100 cm)
    digitalWrite(ledPin, HIGH);
    delay(1000);
    digitalWrite(ledPin, LOW);
    delay(1000);
  }
}
