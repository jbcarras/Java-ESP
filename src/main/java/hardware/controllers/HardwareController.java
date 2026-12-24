package hardware.controllers;

import jssc.SerialPort;
import jssc.SerialPortException;
import jssc.SerialPortList;
import jssc.SerialPortTimeoutException;
import org.apache.log4j.BasicConfigurator;

import static jssc.SerialPort.*;
import static jssc.SerialPort.PARITY_NONE;
import static jssc.SerialPort.PURGE_RXCLEAR;
import static jssc.SerialPort.PURGE_TXCLEAR;

import static hardware.Jarduino.*;

/**
 * Hardware implementation of the {@link Controller} interface.
 *
 * <p>
 * You don't need to know how these methods work, but basically for
 * each method, we transmit a different value to the board. The
 * microcontroller is programmed to interpret these values as
 * different commands.
 * </p>
 */
public class HardwareController implements Controller {

    private SerialPort serialDevice;
    private final long startTime;


    public HardwareController() {
        BasicConfigurator.configure();
        handshake();
        if (serialDevice == null) {
            throw new RuntimeException("**Failed to reach microcontroller**");
        }
        System.out.println("Communication Successful!");
        // when jvm closes, tell microcontroller to reset and close the connection
        Runtime.getRuntime().addShutdownHook(new Thread(this::cleanup));
        startTime = System.currentTimeMillis();
    }

    @Override
    public void pinMode(int pin, PinMode mode) {
        sendCommand(0x80, pin, mode.ordinal());
        readController(false);
    }

    @Override
    public int digitalRead(int pin) {
        sendCommand(0x81, pin);
        return readController(true);
    }

    @Override
    public void digitalWrite(int pin, int value) {
        sendCommand(0x82, pin, value);
        readController(false);
    }

    @Override
    public void delay(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {}
    }

    @Override
    public long millis() {
        return System.currentTimeMillis() - startTime;
    }

    private void handshake() {
        // find serial devices attached to computer
        for (String device : SerialPortList.getPortNames()) {
            SerialPort port = new SerialPort(device);
            try {
                // attempt communication with each serial device
                port.openPort();
                port.setParams(BAUDRATE_57600, DATABITS_8, STOPBITS_1, PARITY_NONE);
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

    private void cleanup() {
        try {
            sendControlMessage(0x09);
            serialDevice.closePort();
        } catch (SerialPortException e) {
            System.err.println("Failed to close port!");
            System.err.println(e.getMessage());
        }
    }

    private void sendControlMessage(int code) {
        try {
            serialDevice.writeBytes(new byte[]{(byte) code, 0x00, 0x00});
        } catch (SerialPortException e) {
            throw new RuntimeException("control message: " + e.getMessage());
        }
    }

    private void sendCommand(int code, int arg) {
        try {
            serialDevice.writeBytes(new byte[]{(byte) code, (byte) arg, 0x00});
        } catch (SerialPortException e) {
            throw new RuntimeException("command message: " + e.getMessage());
        }
    }

    private void sendCommand(int code, int argA, int argB) {
        try {
            serialDevice.writeBytes(new byte[]{(byte) code, (byte) argA, (byte) argB});
        } catch (SerialPortException e) {
            throw new RuntimeException("command message: " + e.getMessage());
        }
    }

    private int readController(boolean sendAck) {
        try {
            byte[] data = serialDevice.readBytes(3, 500);
            if (data[0] != 0x06) {
                System.err.println("data missing acknowledge! received data may not be correct. clearing buffer");
                serialDevice.purgePort(PURGE_RXCLEAR | PURGE_TXCLEAR);
                return 1;
            }
            if (sendAck)
                sendControlMessage(0x06);
            return data[1];

        } catch (SerialPortException e) {
            throw new RuntimeException("controller read: " + e.getMessage());
        } catch (SerialPortTimeoutException e) {
            System.err.println("controller read timeout");
            return 1;
        }
    }
}
