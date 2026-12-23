package hardware;

import jssc.*;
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
public class Controller {

    private static SerialPort serialDevice = null;
    private static long startTime;

    public static final int LED_BUILTIN = 2;

    private Controller() {}

    public enum PinMode {
        INPUT,
        OUTPUT,
    }

    public static void pinMode(int pin, PinMode pinMode) {
        sendCommand(0x80, pin, pinMode.ordinal());
    }

    public static int digitalRead(int pin) {
        sendCommand(0x81, pin);
        return readController();
    }

    public static void digitalWrite(int pin, int value) {
        sendCommand(0x82, pin, value);
    }

    public static int echo(int val) {
        sendCommand(0xFF, val);
        return readController();
    }

    public static void delay(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException _) {}
    }

    public static long millis() {
        return System.currentTimeMillis() - startTime;
    }

    private static void handshake() {
        // find serial devices attached to computer
        for (String device : SerialPortList.getPortNames()) {
            SerialPort port = new SerialPort(device);
            try {
                // attempt communication with each serial device
                port.openPort();
                port.setParams(BAUDRATE_115200, DATABITS_8, STOPBITS_1, PARITY_NONE);
                port.writeBytes(new byte[]{0x02, 0x00, 0x00});
                byte[] response = port.readBytes(3, 500);
                if (response != null && response[0] == 0x06) {
                    // if we get the correct response, tell microcontroller it was received
                    port.writeBytes(new byte[]{0x06, 0x00, 0x00});
                    System.out.println("Using " + device);
                    serialDevice = port;
                    break;
                } else {
                    port.closePort();
                }

            } catch (SerialPortException e) {
                System.err.println("failed to communicate with port " + device);
                System.err.println(e.getMessage());
            } catch (SerialPortTimeoutException e) {
                System.err.println("timed out waiting for " + device);
            }
        }
    }

    private static void cleanup() {
        System.out.println("Closing port...");
        try {
            sendControlMessage(0x09);
            serialDevice.closePort();
        } catch (SerialPortException e) {
            System.err.println("Failed to close port!");
            System.err.println(e.getMessage());
        }
    }

    static {
        handshake();
        if (serialDevice == null) {
            throw new RuntimeException("**Failed to reach microcontroller**");
        }
        System.out.println("Communication Successful!");

        // when jvm closes, tell microcontroller to reset and close the connection
        Runtime.getRuntime().addShutdownHook(new Thread(Controller::cleanup));

        startTime = System.currentTimeMillis();
    }

    private static void sendControlMessage(int code) {
        try {
            serialDevice.writeBytes(new byte[]{(byte) code, 0x00, 0x00});
        } catch (SerialPortException e) {
            throw new RuntimeException("control message: " + e.getMessage());
        }
    }

    private static void sendCommand(int code, int arg) {
        try {
            serialDevice.writeBytes(new byte[]{(byte) code, (byte) arg, 0x00});
        } catch (SerialPortException e) {
            throw new RuntimeException("command message: " + e.getMessage());
        }
    }

    private static void sendCommand(int code, int argA, int argB) {
        try {
            serialDevice.writeBytes(new byte[]{(byte) code, (byte) argA, (byte) argB});
        } catch (SerialPortException e) {
            throw new RuntimeException("command message: " + e.getMessage());
        }
    }

    private static int readController() {
        try {
            byte[] data = serialDevice.readBytes(3, 250);
            if (data[0] != 0x06) {
                System.err.println("data missing acknowledge! received data may not be correct");
            }
            return data[1];

        } catch (SerialPortException e) {
            throw new RuntimeException("controller read: " + e.getMessage());
        } catch (SerialPortTimeoutException e) {
            throw new RuntimeException("controller read timeout: " + e.getMessage());
        }
    }
}
