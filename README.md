# Jarduino (working title)

A set of programs to enable communication between a microcontroller and a Java program in a way that simulates programming using the Arduino library.

It's not at all a substitute for any sort of embedded programming, and only exists as a means to an end to enable interacting with hardware in CSE 116 at UB, a Java- and OOP-centric course.

## Usage

Flash the [Arduino program](./src/main/arduino/uart_intep/uart_intep.ino) to a compatible board. Plug the board into your computer such that the serial port is accessible.

Ensure that the PinMode enum definition order in [Jarduino.java](./src/main/java/hardware/Jarduino.java) line up with your board.

Import and use one of the static methods in the Jarduino class. It'll automatically try to find and connect to the board.
