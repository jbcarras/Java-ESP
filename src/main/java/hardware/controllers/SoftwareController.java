package hardware.controllers;

import java.util.ArrayList;

import static hardware.Jarduino.*;

/**
 * Software implementation of the {@link Controller} interface.
 *
 * <p>
 * This is mainly used for testing. It's not important how the
 * pins are being simulated here; the output of the tests will
 * explain why anything isn't working.
 * </p>
 */
public class SoftwareController implements Controller {

    private long currentTime = 0;
    private final SoftwarePin[] pins = new SoftwarePin[256];

    public SoftwareController() {
        for (int i = 0; i < 256; i++) {
            pins[i] = new SoftwarePin();
        }
    }

    public SoftwarePin[] getPins() {
        return this.pins;
    }

    public record Event(long time, int state){}

    public static class SoftwarePin {
        PinMode mode = PinMode._UNUSED1;
        int currentState = -1;
        ArrayList<Event> events = new ArrayList<>();
    }

    @Override
    public void pinMode(int pin, PinMode mode) {
        if (pin > 0 && pin <= 255) {
            pins[pin].mode = mode;
            pins[pin].currentState = LOW;
        }
    }

    @Override
    public int digitalRead(int pin) {
        if (pin > 0 && pin <= 255 && pins[pin].mode == PinMode.INPUT) {
            return pins[pin].currentState;
        }
        return -1;
    }

    @Override
    public void digitalWrite(int pin, int value) {
        if (pin > 0 && pin <= 255 && pins[pin].mode == PinMode.OUTPUT) {
            pins[pin].currentState = value;
            pins[pin].events.add(new Event(currentTime, value));
        }
    }

    @Override
    public void delay(long millis) {
        currentTime += millis;
    }

    @Override
    public long millis() {
        return currentTime;
    }
}
