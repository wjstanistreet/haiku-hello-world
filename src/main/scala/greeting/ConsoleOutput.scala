package greeting

object ConsoleOutput:
  def printGreeting(message: String): Unit =
    println(message)

  def printWithBorder(message: String, borderChar: String = "*"): Unit =
    val border = borderChar * (message.length + 4)
    println(border)
    println(s"$borderChar $message $borderChar")
    println(border)
