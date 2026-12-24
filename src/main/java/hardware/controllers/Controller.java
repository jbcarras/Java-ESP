package hardware.controllers;

public interface Controller {

    void pinMode(int pin, PinMode mode);

    int digitalRead(int pin);

    void digitalWrite(int pin, int value);

    void delay(long millis);

    long millis();

    enum PinMode {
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
}
