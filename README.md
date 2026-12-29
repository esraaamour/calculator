# Calculator App

A simple Android calculator built with Kotlin and XML layouts.

## Features

- Addition, subtraction, multiplication and division
- Decimal numbers
- Chained operations, such as 2 + 3 + 4
- Delete the last digit or clear everything
- Division by zero shows an error message instead of crashing

## How It Works

1. The user enters the first number.
2. The user chooses an operator. The number and operator appear on the top line.
3. The user enters the second number.
4. Pressing = shows the full operation and its result.

Calculations use `BigDecimal`, so decimal operations such as 0.1 + 0.2 give 0.3.

## Project Structure

- `MainActivity.kt`: button handling and calculator logic
- `activity_main.xml`: user interface

## Limitations

- Operations are calculated in the order entered, so 2 + 3 * 4 = 20.
- The first number cannot be typed as a negative number.

## Author

Esraa Amour
