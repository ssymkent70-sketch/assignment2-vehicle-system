# Assignment 2: Vehicle Management System

## Project Overview
This is a small Java program for managing vehicles and their drivers. It has three types of vehicles: car, motorcycle and truck.

- Inheritance: `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- Abstraction: `Vehicle` is an abstract class, so we cannot create its object directly.
- Association: every `Vehicle` has a `Driver` field. One driver can be assigned to several vehicles.

## Class Hierarchy
`Vehicle` is the superclass. It has `brand`, `year`, a constructor, two abstract methods (`startEngine`, `stopEngine`) and the method `displayInfo`.

- `Car` adds `doors` and `fuelType`
- `Motorcycle` adds `hasSidecar`
- `Truck` adds `capacity` and `numAxles`

`Vehicle` is the direct superclass of these classes, and `Object` is their indirect superclass.

### Overridden methods
Each subclass overrides `startEngine` and `stopEngine` and prints its own message. Each constructor calls `super(brand, year)`.

### Access modifiers
- `private`: fields of `Driver` and of the subclasses, and `driver` in `Vehicle`
- `protected`: `brand` and `year`, so subclasses can use them
- default (no modifier): `startEngine`, `stopEngine`, `displayInfo`, `displayDriver`, `displayDriverInfo`
- `public`: classes, constructors, `setDriver` and `main`

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshots

![Program output](C:\Users\user\Downloads\output.png.jpeg)

## Reflection
Inheritance made the design simpler because `brand`, `year` and the driver logic are written only once in `Vehicle`. Method overriding lets each vehicle start and stop in its own way, while the loop in `Main` works with all of them as `Vehicle`.

The difficult part was choosing access modifiers. `protected` gives access to subclasses, but also to other classes in the same package. Default access works only inside the same package, so if the classes were moved to different packages, some methods would not be visible.