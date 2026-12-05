# Setup Instructions

## JDK Version Used

```
$ java -version
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-24.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-24.04.1-Ubuntu, mixed mode, sharing)

$ javac -version
javac 21.0.13.1
```

> Replace the block above with the output from your own machine, and add a screenshot if required.

## Installing the JDK

1. Download a JDK (17 or later) — e.g. Eclipse Temurin from adoptium.net or Oracle JDK.
2. Install it and set `JAVA_HOME` to the install folder.
3. Add `JAVA_HOME/bin` to your `PATH`.
4. Open a new terminal and verify with `java -version` and `javac -version`.

## Hello World Program

`HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run:

```
$ javac HelloWorld.java      # produces HelloWorld.class (bytecode)
$ java HelloWorld            # JVM loads and runs the bytecode
Hello, World!
```

What happened:

1. `javac` (part of the JDK) compiled the source file into `HelloWorld.class`, which contains bytecode.
2. `java` started the JVM, which loaded the class and called its `main` method.
3. `main` printed the text to the console.

<!-- Add screenshot here, e.g. ![Hello World run](images/hello_world.png) -->

## Running LearnTrack

See the "How to Compile and Run" section in the root `README.md`.
