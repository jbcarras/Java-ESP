#set document(title: "Morse Code Lab Activity")
#set page("us-letter", margin: 1in)

#set page(
  header: context {
    if counter(page).get().first() > 1 [#document.title #h(1fr) CSE 116: _Introduction to Computer Science II_ #v(-2mm) #line(length: 100%)]
  },
  numbering: "1",
  footer: context align(center, [\- #counter(page).display("1") \-])
)

#{
    set align(center)
    context [= #document.title]
    [CSE 116\ ]
    datetime.today().display("[month repr:long] [day], [year]")
}
#{
[\ ] * 3
}

= Introduction

In this lab, you will be writing code to play back morse code sequences on an LED using a microcontroller.

If you're unfamiliar, morse code is an encoding that represents letters as a series of dots (often represented as ".") and dashes (often represented as "-").
For example, the letter "A" is represented by a dot and a dash (".-").

Morse code is also often represented physically through light or sound. In this case, a dot would be represented by a pulse of 1 time unit and a dash by a pulse of 3 time units (with 1 time unit between each signal). Here, we'll use the microcontroller so we can visually show morse code sequences on a physical LED.

= Requirements

== Circuit

Wire up an LED to any of the IO pins on the microcontroller board. Make sure that the wire coming from the pin goes into the anode (the long leg) and the wire going to ground goes into the cathode (the short leg). Make sure you have a resistor wired in series with the LED, either between the wire coming out of the microcontroller and the anode, or between the cathode and ground.

== The Dot and Dash Classes

Create classes named Dot and Dash that implement the provided Signal interface. These classes should both have constructors that take in a single `int` representing the pin number the Led is connected to.

Additionally, override the `show` method in both classes to have the correct behavior. For the Dot class, this method should set the pin HIGH for 100ms before setting the pin LOW. For the Dash classes, this method should set the pin HIGH for 300ms before setting the pin LOW.

== The Sequence Class

Create a class named Sequence. This class will represent a sequence of letters in morse code via a LinkedListNode stored as an instance variable.

If you wish to create a constructor for this class, it must take no parameters.

Create a getter and setter for the aforementioned LinkedListNode called `getSequence` and `setSequence` respectively.

Create a method named `addSignal` that takes a single parameter of type Signal and returns void. This method should append the Signal specified in the parameter to the end of the Linked List.

Finally, create a method named `showSequence` that takes no parameters and returns void.
This method should iterate through each of the Signals stored in the Linked List and, on each one, call the `show` method. Between each call to the `show` method, there should be a delay of 100ms per the morse code standard.

== Demonstration

Using this code, create a main method that displays a sequence of your chosing on the LED.
You can do this by creating an instance of the Sequence class and repeatedly calling `addSignal`,
passing in instances of Dot and Dash with the desired pin for the LED. Calling `showSequence` on this Sequence
should play back the sequence you created by adding Signals.

Calling `showSequence` is analagous to displaying a single letter. If you wish to display a word (or some other sequence of letters),
you can do so by creating multiple Sequence objects and then calling `showSequence`, with a delay of 300ms between each one to indicate a break between letters. Creating a sentence is similar, but with an additional delay of 700ms between each word.

= Grading

This lab activity is worth 25 points. The points will be divided up as follows:
- _10 points_ - Passing our correctness tests for Dot, Dash, and Sequence.
- _5 points_ - Building the circuit on a breadboard.
- _10 points_ - Demonstrating the working sequence.

You may consult course materials while working on this lab.
You are encouraged to discuss and cooperate on this activity with your
fellow lab students, but you must write your own code and build your own circuit.

= Submission

Run the provided Zipper to create the archive you should submit to Autolab. The autograder will run correctness tests for Dot, Dash, and Sequence. Even if you don't finish this activity, you should submit any code you have to Autolab.

The submission spot will close at the end of your lab session.