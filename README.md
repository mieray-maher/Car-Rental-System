# Car Rental System

A simple console-based car rental system written in Java, built to apply the core concepts of Object-Oriented Programming (OOP).

## Features

- View the available cars
- Rent a car for a chosen number of days
- See the total price and confirm before renting
- Return a rented ca

## Project Structure

| File | Description |
|------|-------------|
| `Main.java` | Entry point; adds the sample cars and starts the menu |
| `CarRentalSystem.java` | Handles the menu, renting and returning |
| `Car.java` | Car details, availability and price calculation |
| `Customer.java` | Customer details |
| `Rental.java` | A rental record linking a car and a customer |

## How to Run

Requires the Java Development Kit (JDK) 8 or later. From the folder containing the source files:

```bash
javac *.java
java Main
```

## Notes

Data is kept in memory only, so it vanishes when the program terminate.
