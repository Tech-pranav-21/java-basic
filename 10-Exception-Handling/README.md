# 10 - Exception Handling

**Learning Status:** Not Started

## 1. Topic Introduction
Exception handling allows Java programs to handle runtime errors gracefully without crashing, separating normal business logic from error-recovery logic.

## 2. Concepts to Learn
- Exception hierarchy (`Throwable` → `Error` vs. `Exception`)
- Checked vs. unchecked (runtime) exceptions
- `try`, `catch`, multi-catch, and `try-with-resources`
- `finally` block guarantees and cleanup
- `throw` vs. `throws` keywords
- Creating and using custom exception classes

## 3. Important Subtopics
- `01-Try-Catch/` — Catching specific exceptions safely
- `02-Finally/` — Resource cleanup and execution guarantees
- `03-Throw-and-Throws/` — Explicit throwing and method exception propagation
- `04-Custom-Exceptions/` — Domain-specific checked/unchecked exceptions

## 4. Expected Learning Outcomes
- Handle runtime failures gracefully using `try-catch`, `finally`, and `try-with-resources`.
- Differentiate checked vs. unchecked exceptions and design custom domain exceptions.

## 5. Suggested Practice Exercises
1. Handle `ArithmeticException` and `InputMismatchException` in a division calculator.
2. Demonstrate `try-with-resources` with `Scanner` or file streams.
3. Create an `InsufficientFundsException` for a banking withdrawal method.

## 6. Related Java Programs
_No dedicated standalone Exception Handling programs added yet._ (Note: `try-catch` for `NumberFormatException` and `DateTimeParseException` is used in [`13-Mini-Projects/05-Inventory-Management-System/InventoryManagementSystem.java`](../13-Mini-Projects/05-Inventory-Management-System/InventoryManagementSystem.java).)
