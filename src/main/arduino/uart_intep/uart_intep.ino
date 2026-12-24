void reset();

void setup() {
  pinMode(2, OUTPUT);
  Serial.begin(57600);
  while (!Serial);
  Serial.setTimeout(250);

  reset();
}

void waitForAck() {
  while (true) {
    while (Serial.available() < 3);
    uint8_t buf[3];
    Serial.readBytes(buf, 3);
    if (buf[0] == 0x06) {
      return;
    }
  }
}

void sendAck() {
  uint8_t res[3] = {0x06, 0x00, 0x00};
  Serial.write(res, 3);
}

void reset() {
  digitalWrite(2, HIGH);
  Serial.flush();
  bool ready = false;
  while (!ready) {
    uint8_t read[3];
    Serial.readBytes(read, 3);
    if (read[0] == 0x02) {
      sendAck();
      while (Serial.available() < 3);
      uint8_t buf[3];
      Serial.readBytes(buf, 3);
      if (buf[0] == 0x06) {
        digitalWrite(2, LOW);
        ready = true;
        break;
      }
    }
  } 
}

void loop() {
  if (Serial.available() >= 3) {
    uint8_t buf[3]; 
    Serial.readBytes(buf, 3);

    switch (buf[0]) {

      // reset
      case 9: {
        reset();
        break;
      }

      case 0x80: {
        pinMode(buf[1], buf[2]);
        sendAck();
        break;
      }

      case 0x81: {
        uint8_t res[3] = {0x06, digitalRead(buf[1]), 0x00};
        Serial.write(res, 3);
        waitForAck();
        break;
      }

      case 0x82: {
        digitalWrite(buf[1], buf[2]);
        sendAck();
        break;
      }

      case 0xFF: {
        uint8_t res[3] = {0x06, buf[1], 0x00};
        Serial.write(res, 3);
        waitForAck();
        break;
      }

      default: break;
    }

  }

}
