# Communication

Communication is done over UART with a baud rate of 115200, 8 data bits, 1 stop bit, and no parity bits.

A message being "received" refers to reading 3 bytes over UART, e.g.
```c
uint8_t buf[3]; 
Serial.readBytes(buf, 3);
```

A message being "sent" refers to sending 3 bytes over UART, e.g.
```c 
uint8_t ack[3] = {0x06, 0x00, 0x00};
Serial.write(ack, 3);
```


## Format

### Control Message

| Bit 0 | Bits 1-7 | Bits 8-15 | Bits 16-23 | 
|-------|----------|-----------|------------|
| 0     | Opcode   | Data (if any) | 00000000 |

The opcode should be one of the following:

| Opcode | Significance |
|--------|--------------|
| 0x02 | Start Handshake|
| 0x06 | Acknowledge | 
| 0x09 | Disconnect |

"Start Handshake" is only used for the handshake and is described there. "Acknowledge"'s use in the handshake is described in that section as well; one should also be sent every time the microcontroller receives a message.

If "Disconnect" is received, the microcontroller should effectively restart and start waiting for a new handshake.

### Command Message

| Bit 0 | Bits 1-7 | Bits 8-15 | Bits 16-23 |
|-------|----------|-----------|------------|
| 1     | Opcode   | Argument 1 (if any) | Argument 2 (if any) |

The opcode should be one of the following:

| Opcode | Significance | 
|--------|--------------|
| 0x00   | `pinMode(a, b)` |
| 0x01   | `digitalRead(a)` |
| 0x02  | `digitalWrite(a, b)` |
| 0x7F | Echo |

If you're looking at the entire first byte, that is:
| Byte 0 | Significance | 
|--------|--------------|
| 0x80   | `pinMode(a, b)` |
| 0x81   | `digitalRead(a)` |
| 0x82  | `digitalWrite(a, b)` |
| 0xFF | Echo |

#### Implementation Notes:
`digitalRead`
- When one of these messages is received, an "acknowledge" message should be sent to Java with the "Data" field matching the value of the pin specified by "Argument 1"

Echo
- If received, an "acknowledge" message should be sent from the microcontroller to Java with the "Data" field matching the "Argument 1" field. E.g. `{0xFF, 0x21, 0x00}` should be responded to with `{0x06, 0x21, 0x00}`.


## Handshake

The following process should occur before any further communication between Java and the microcontroller:

1. Microcontroller waits for a 3-byte message of `0x02`, `0x00`, `0x00`.
2. Microcontroller sends back an empty "acknowledge" message (i.e. `0x06`, `0x00`, `0x00`)
3. Microcontroller waits for an "acknowledge" message

Once that second acknowledgement is received, the microcontroller can start listening for other messages.