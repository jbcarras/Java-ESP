# Java API Reference

The API is heavily inspired by the Arduino C library. 

As soon as any method of this API is referenced, communication is automatically configured. When the microcontroller is waiting for a connection, the builtin LED will be on. It shuts off once a communication is established, and turns back on when it ends.

Alongside the LED on the board, the program outputs `Communication Successful!` once communication is successfully established. Otherwise, an error message will occur alongside a RuntimeException.

## Functions

You can access these functions by importing the Controller class, or by including `import static hardware.Controller.*;` at the top of the file. If you do the latter, you won't have to include `Controller.` when you call any of these methods.

### `pinMode(int pin, PinMode mode)`
Sets the specified pin to be either an input or output. The second argument can either be `PinMode.INPUT` or `PinMode.OUTPUT`. If a pin is an input, you can use `digitalRead` to read from it. If it's an output, you can use `digitalWrite` to write to it.

### `digitalRead(int pin)`
Reads the specified pin, returning either HIGH (1) or LOW (0). This value depends on the voltage at the specified pin, if there's no (or low) voltage it will return LOW, otherwise if there's a high enough voltage (around 3.3V) it will return HIGH.

You should not call this method unless you called `pinMode(pin, PinMode.INPUT)` first.

### `digitalWrite(int pin, int data)`
Writes either 0 or 1 to the specified pin. If a 0 is written, the specified pin will output 0 (or a very low) voltage. If a 1 is written, the specified pin will output a high voltage of around 3.3V.

You should not call this method unless you called `pinMode(pin, PinMode.OUTPUT)` first.

### `delay(long millis)`
Stop executing code for the specified number of milliseconds. (A long is just an int that can potentially take larger values)

### `millis()`
Return the number of milliseconds that the program has been running.