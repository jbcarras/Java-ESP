package activity;

import static hardware.Controller.*;

public class Main {
    public static void main(String[] args) {
        pinMode(LED_BUILTIN, PinMode.OUTPUT);
        while(millis() < 10000) {
            digitalWrite(LED_BUILTIN, HIGH);
            delay(500);
            digitalWrite(LED_BUILTIN, LOW);
            delay(500);
        }
    }
}

