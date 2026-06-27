package greeting

case class Greeter(name: String):
  def greet(): String =
    s"Hello, $name! 🎉"

  def greetWithEmoji(emoji: String = "👋"): String =
    s"$emoji Hello, $name!"
