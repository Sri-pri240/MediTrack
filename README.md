# MediTrack — Clinic & Appointment Management System

A modular, menu-driven Core Java application demonstrating OOP principles, Java Collections, Generics, Exception Handling, File I/O, Design Patterns, and Java Streams.

## Features Implemented
- **Core & Advanced OOP:** Inheritance (`MedicalEntity -> Person -> Doctor/Patient`), Polymorphism (overloaded `searchPatient()`, overridden `getDetails()` & `matchesKeyword()`), Deep Cloning (`Cloneable` on `Patient` & `Appointment`), Immutability (`BillSummary`), and Enums (`Specialization`, `AppointmentStatus`).
- **Utilities & Generics:** Generic `DataStore<T>`, Singleton `IdGenerator` with `AtomicInteger`, centralized `Validator`, and `CSVUtil` with `try-with-resources`.
- **Bonus Features:**
  1. **File I/O Persistence:** Save/load records via CSV using `--loadData` CLI flag.
  2. **Design Patterns:** Singleton (`IdGenerator`), Factory-style billing (`STANDARD` vs `INSURANCE`).
  3. **Rule-Based AI Helper:** Symptom-to-specialization recommendation and appointment slot suggestions.
  4. **Java 8+ Streams & Lambdas:** Specialization filtering, average fee calculation, and appointment analytics.

## How to Run from Command Line
```bash
javac -d bin src/com/airtribe/meditrack/**/*.java src/com/airtribe/meditrack/*.java
java -cp bin com.airtribe.meditrack.Main --loadData
```
Submitted by Team MediTrack.
