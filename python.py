const int pulsepin = A0; 
 const int breathPin = A1; # type: ignore
  const int buzzerPin = 8; # type: ignore
 const int ledPin = 9; # type: ignore
 unsigned long serialInterval = 500; # type: ignore
 unsigned long lastSerial = 0; # type: ignore
 void setup() {                # type: ignore
  pinMode(buzzerPin, OUTPUT); # type: ignore
  pinMode(ledPin, OUTPUT); # type: ignore
  digitalWrite(buzzerPin, LOW); # type: ignore
  analogWrite(ledPin, 0); # type: ignore
  Serial.begin(115200); # type: ignore
  Serial.println("Smart Helmet Starter - begin"); # type: ignore
 } # type: ignore
 void loop() { # type: ignore
  int pulseRaw = analogRead(pulsePin); # type: ignore
  int breathRaw = analogRead(breathPin); # type: ignore
  unsigned long now = millis();  # type: ignore
  if (now - lastSerial > serialInterval) { # type: ignore
    Serial.print("PulseRaw: "); Serial.print(pulseRaw);
    Serial.print("  | BreathRaw: "); Serial.println(breathRaw);
    lastSerial = now;
  }
  if (pulseRaw > 650) {
    analogWrite(ledPin, 255);
    digitalWrite(buzzerPin, HIGH);
    delay(120);
    analogWrite(ledPin, 0);
    digitalWrite(buzzerPin, LOW);
  }
  delay(20);
 } 