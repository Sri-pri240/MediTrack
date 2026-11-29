# JVM Architecture & Internals Report

## 1. JDK vs JRE vs JVM
- **JVM (Java Virtual Machine):** Abstract machine that executes Java bytecode (`.class` files) and provides platform independence.
- **JRE (Java Runtime Environment):** Contains JVM + core Java class libraries required to run Java applications.
- **JDK (Java Development Kit):** Superset of JRE containing development tools such as `javac` (compiler), `jdb` (debugger), and `javadoc`.

## 2. Class Loader Subsystem
- **Loading:** Reads `.class` bytecode via Bootstrap, Platform (Extension), and Application ClassLoaders using the Parent Delegation Model.
- **Linking:**
  - *Verification:* Ensures bytecode adheres to JVM safety rules.
  - *Preparation:* Allocates memory for static variables and assigns default values.
  - *Resolution:* Replaces symbolic references with direct memory references.
- **Initialization:** Executes `static` blocks and assigns actual initial values (e.g., `Constants.TAX_RATE`).

## 3. Runtime Data Areas
- **Method Area:** Stores class-level metadata, static variables, and constant pool (shared across threads).
- **Heap:** Stores all object instances (`Doctor`, `Patient`, `Appointment`) and arrays (shared across threads; managed by Garbage Collector).
- **JVM Stack:** Thread-private memory storing stack frames, local variables, and partial results per method call.
- **PC (Program Counter) Register:** Holds the address of the currently executing JVM instruction for each thread.
- **Native Method Stack:** Supports native (C/C++) methods invoked via JNI.

## 4. Execution Engine: Interpreter vs JIT Compiler
- **Interpreter:** Reads and executes bytecode line-by-line (fast startup, slower repeated execution).
- **JIT (Just-In-Time) Compiler:** Identifies "hotspots" (frequently executed loops/methods) and compiles them directly into native machine code for high performance.

## 5. Write Once, Run Anywhere (WORA)
Java source code compiles into platform-neutral **bytecode** (`.class`), which any OS (Windows, Linux, macOS) can execute as long as a compatible JVM is installed.
