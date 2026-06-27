# Testing Claude CLI
This is a little entry project, testing Claude Haiku 4.5, after getting to try the Claude CLI in a hackathon.

I gave Claude a blank Scala project called `hello-world` and asked it to create an "impressive hello world," seeing how 
it would interpret the word 'impressive'. This is what it came up with:

# Hello World - Scala 3 Edition 🚀

A sophisticated "Hello World" application built with **Scala 3**, demonstrating best practices and modern language features.

## Features ✨

- **Modern Scala 3 Syntax**: Uses the latest Scala 3 features (main methods, case classes, string interpolation)
- **Modular Architecture**: Organized into logical packages (`greeting`)
- **Pure Functions**: Functional programming principles applied throughout
- **Unit Tests**: Comprehensive test suite included
- **Friendly Output**: ASCII art and emoji support for delightful output

## Project Structure

```
src/
├── main/scala/
│   ├── Main.scala                    # Entry point
│   └── greeting/
│       ├── Greeter.scala            # Core greeting logic
│       └── ConsoleOutput.scala       # Output formatting utilities
└── test/scala/
    ├── greeting/
    │   └── GreeterTest.scala        # Unit tests
    └── TestRunner.scala             # Test execution
```

## Building

### Requirements
- Scala 3.8.4+
- JDK 11+

### Compile
```bash
sbt compile
```

### Run Main Application
```bash
sbt run
```

### Run Tests
```bash
sbt test
```

## Example Usage

### Basic Greeting
```scala
val greeter = Greeter("Alice")
println(greeter.greet())  // Output: Hello, Alice! 🎉
```

### Custom Emoji Greeting
```scala
val greeter = Greeter("Bob")
println(greeter.greetWithEmoji("🎊"))  // Output: 🎊 Hello, Bob!
```

### Fancy Bordered Output
```scala
ConsoleOutput.printWithBorder("Hello, World!")
// Output:
// *********************
// * Hello, World! *
// *********************
```

## Code Highlights

### Immutable Data with Case Classes
```scala
case class Greeter(name: String)
```

### Functional String Building
```scala
def greet(): String = s"Hello, $name! 🎉"
```

### Scala 3 Main Method
```scala
@main def main(): Unit = 
  val greeter = Greeter("World")
  ConsoleOutput.printGreeting(greeter.greet())
```

## Development

### Add Dependencies
Edit `build.sbt` and add to `libraryDependencies`:
```scala
"org.typelevel" %% "cats-core" % "2.9.1",
```

### Enable Strict Compilation
The project includes strict compiler settings:
- `-deprecation`: Warn about deprecated features
- `-feature`: Require explicit feature imports
- `-unchecked`: Warn about unchecked operations
- `-Xfatal-warnings`: Treat warnings as errors

## License

MIT License - Feel free to use this as a template for your own projects!

---

**Made with ❤️ in Scala 3**
