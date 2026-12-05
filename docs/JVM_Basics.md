# JVM Basics

## JDK, JRE and JVM

- **JVM (Java Virtual Machine)** – the engine that actually runs Java programs. It loads `.class` files, verifies them, and executes the bytecode (interpreting it and compiling hot parts to native machine code with the JIT compiler). It also manages memory through garbage collection.
- **JRE (Java Runtime Environment)** – the JVM plus the standard class libraries (`java.lang`, `java.util`, etc.). It is everything you need to *run* a Java program.
- **JDK (Java Development Kit)** – the JRE plus development tools such as the compiler `javac`, `jar`, `javadoc` and the debugger. It is what you need to *write and build* Java programs.

Simple way to remember it: **JDK ⊃ JRE ⊃ JVM**.
(Since Java 11, a separate JRE download is no longer offered — you install the JDK, which includes the runtime.)

## What is Bytecode?

When you run `javac Student.java`, the compiler does not produce machine code for your CPU. It produces `Student.class`, which contains **bytecode**: a compact, platform-neutral instruction set designed for the JVM. The JVM then translates that bytecode into the native instructions of whatever machine it is running on.

## "Write Once, Run Anywhere"

Because Java source is compiled to bytecode rather than to a specific CPU's machine code, the same `.class` files can run on any operating system that has a JVM — Windows, macOS or Linux. The platform-specific work is done by the JVM, not by your program.

So a developer writes and compiles the program once, and it runs anywhere a compatible JVM is installed, without changing or recompiling the code. This is what made Java popular for applications that must run across many different machines.
