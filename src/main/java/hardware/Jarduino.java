package hardware;

import static hardware.controllers.Controller.*;

import hardware.controllers.Controller;
import hardware.controllers.HardwareController;
import hardware.controllers.SoftwareController;
import jssc.*;
import org.apache.log4j.BasicConfigurator;

import static jssc.SerialPort.*;

/**
 * A collection of static methods to send commands to the microcontroller.
 * <p>
 * You don't need to know how these methods work, but basically for
 * each method, we transmit a different value to the board. The
 * microcontroller is programmed to interpret these values as
 * different commands.
 * </p>
 *
 * @implNote Due to the private constructor, you cannot create an instance of this class.
 * Instead, access these methods using the class name, or by using <code>import static</code>.
 *
 */
public class Jarduino {

    private static Controller controller;
    public static final int LED_BUILTIN = 2;

    public static final int LOW = 0;
    public static final int HIGH = 1;

    private Jarduino() {}

    /**
     * Enable the specified pin on the microcontroller.
     *
     * @param pin The pin to enable
     * @param mode PinMode.INPUT if this pin is an input (i.e. you're reading from it), PinMode.OUTPUT if this pin
     *             is an output (i.e. you're writing to it)
     */
    public static void pinMode(int pin, PinMode mode) {
        controller.pinMode(pin, mode);
    }

    /**
     * Read the digital value at the specified pin.
     *
     * @param pin The pin to read. This pin must have already been set up as an INPUT.
     * @return The digital value of the pin, HIGH if there's a high voltage and LOW otherwise.
     */
    public static int digitalRead(int pin) {
        return controller.digitalRead(pin);
    }

    /**
     * Write a digital value to the specified pin.
     *
     * @param pin The pin to write the digital value to.
     * @param value HIGH/1 to write a high value, making the pin output a voltage,
     *              or LOW/0 to write a low value.
     */
    public static void digitalWrite(int pin, int value) {
        controller.digitalWrite(pin, value);
    }

    /**
     * Delay executing further code for the specified number of
     * milliseconds.
     * This delay happens in Java, not on the microcontroller.
     *
     * @param millis The number of milliseconds to delay.
     */
    public static void delay(long millis) {
        controller.delay(millis);
    }

    /**
     * The number of milliseconds the program has been running.
     * Computed by Java, not the microcontroller.
     *
     * @return The number of milliseconds the program has been running.
     */
    public static long millis() {
        return controller.millis();
    }

    public static void setController(Controller c) {
        controller = c;
    }

    static {
        try {
            controller = new HardwareController();
        } catch (RuntimeException e) {
            System.err.println("couldn't connect to microcontroller. switching to software simulation");
            controller = new SoftwareController();
        }
    }
}
