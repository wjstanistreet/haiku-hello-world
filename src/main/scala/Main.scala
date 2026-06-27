import greeting.Greeter
import greeting.ConsoleOutput

@main def main(): Unit =
  val greeter = Greeter("World")
  ConsoleOutput.printGreeting(greeter.greet())
