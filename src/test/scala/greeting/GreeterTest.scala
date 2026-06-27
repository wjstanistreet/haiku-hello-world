package greeting

import scala.language.postfixOps

class GreeterTest:
  def testGreeting(): Unit =
    val greeter = Greeter("Alice")
    assert(greeter.greet() == "Hello, Alice! 🎉")
    println("✓ testGreeting passed")

  def testGreetingWithEmoji(): Unit =
    val greeter = Greeter("Bob")
    assert(greeter.greetWithEmoji("👋") == "👋 Hello, Bob!")
    println("✓ testGreetingWithEmoji passed")

  def testGreetingWithDefaultEmoji(): Unit =
    val greeter = Greeter("Charlie")
    assert(greeter.greetWithEmoji() == "👋 Hello, Charlie!")
    println("✓ testGreetingWithDefaultEmoji passed")

  def runAllTests(): Unit =
    testGreeting()
    testGreetingWithEmoji()
    testGreetingWithDefaultEmoji()
    println("\nAll tests passed! ✨")
