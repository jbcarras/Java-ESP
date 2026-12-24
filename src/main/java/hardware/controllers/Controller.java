package hardware.controllers;

import static hardware.Jarduino.*;
import hardware.Jarduino;


/**
 * <p>
 * Interface used by the internal code.
 * This allows us to switch between sending commands to
 * hardware or simulating them in software.
 * </p>
 *
 * <p>
 * These methods are called by the static methods in the
 * {@link Jarduino} class, where they are properly documented.
 * </p>
 */
public interface Controller {

    void pinMode(int pin, PinMode mode);

    int digitalRead(int pin);

    void digitalWrite(int pin, int value);

    void delay(long millis);

    long millis();

}
