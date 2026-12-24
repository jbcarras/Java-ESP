package hardware;

import hardware.controllers.Controller;
import hardware.controllers.HardwareController;
import hardware.controllers.SoftwareController;
import jssc.*;

/**
 * A collection of static methods representing hardware operations.
 *
 * @implNote Due to the private constructor, you cannot create an instance of this class.
 * Instead, access these methods using the class name, or by using <code>import static</code>.
 *
 */
public class Jarduino {

    // The IO pin corresponding to the LED on the board.
    public static final int LED_BUILTIN = 2;

    // A constant representing a low voltage.
    public static final int LOW = 0;

    // A constant representing a high voltage.
    public static final int HIGH = 1;

    /**
     * Since this class only contains static methods, we don't need to
     * make instances of it. This syntax effectively prevents you
     * from doing that.
     */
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

    /**
     * Different possible pin modes you can choose from when calling
     * {@link #pinMode}. Many of these are not going to be needed.
     * <p>
     * The syntax for a variable storing one of these would be like
     * <code>PinMode varName = PinMode.INPUT</code>.
     * </p>
     */
    public enum PinMode {
        _UNUSED0,
        INPUT,
        _UNUSED1,
        OUTPUT,
        PULLUP,
        INPUT_PULLUP,
        PULLDOWN,
        INPUT_PULLDOWN,
        OPEN_DRAIN,
        OUTPUT_OPEN_DRAIN,
        ANALOG
    }

    /**
     * You shouldn't use this method. It allows you to switch between
     * sending commands to hardware or simulating them in hardware, which
     * is how we're able to test this code.
     *
     * @param c The controller to use for each method.
     */
    public static void setController(Controller c) {
        controller = c;
    }

    /*
        This block of code essentially tries to find a configured microcontroller attached to the computer.
        If it doesn't find one, it will just switch to using a software simulation.
     */
    private static Controller controller;
    static {
        try {
            controller = new HardwareController();
        } catch (RuntimeException e) {
            System.err.println("couldn't connect to microcontroller. switching to software simulation");
            controller = new SoftwareController();
        }
    }
}
