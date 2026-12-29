# Uldana

A Java console application demonstrating encapsulation, validation, inheritance, polymorphism, an interface, and object relationships.

## Project structure

```text
Uldana/
├── src/
│   └── hospitalmanagementsystem/
│       ├── Main.java
│       ├── Person.java
│       ├── Patient.java
│       ├── Doctor.java
│       ├── Department.java
│       ├── Appointment.java
│       ├── AppointmentDetails.java
│       └── Billable.java
├── docs/
│   ├── UML_Diagram.png
│   └── Test_Cases.md
├── README.md
└── .gitignore
```

## Requirements

- JDK 17 or newer.
- IntelliJ IDEA.

## Run

1. Open this folder in IntelliJ IDEA.
2. Make sure `src` is marked as the Sources Root if IntelliJ does not detect it.
3. Open `src/hospitalmanagementsystem/Main.java`.
4. Run `Main`.

## Features

- Person superclass with generated unique IDs.
- Patient and Doctor subclasses with validated fields.
- Patient billing through the `Billable` interface.
- Department aggregation, Appointment association, and AppointmentDetails composition.
- Repeating console menu with input validation.
- Runtime polymorphism through a `Person[]` array.

## Notes

The sample patient and doctor information is fictional. IDs are generated in sequence and are unique across both subclasses because the counter is declared in `Person`.
