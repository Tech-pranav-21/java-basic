# Java Basic — Beginner to Advanced Java Learning Portfolio

Welcome to my structured Java learning repository! This repository documents my journey from core Java fundamentals to Object-Oriented Programming, Collections, Exception Handling, File I/O, Advanced Java, and practical console mini-projects.

**Author:** Pranav ([Tech-pranav-21](https://github.com/Tech-pranav-21))<br>
**Language:** Java<br>
**Primary IDE:** IntelliJ IDEA<br>

---

## 1. Repository Introduction
This repository is organized as a progressive, topic-by-topic Java portfolio. Each section contains focused practice programs, problem-solving exercises, and topic documentation (`README.md`) to track learning progress and serve as a clean reference for internships and technical interviews.

## 2. Learning Objectives
- Build strong foundations in Java syntax, variables, data types, operators, and control flow.
- Develop logical thinking through loops, pattern problems, methods, arrays, and strings.
- Master Object-Oriented Programming (OOP) principles and clean class design.
- Learn the Java Collections Framework, Generics, Exception Handling, and File I/O.
- Explore modern Java features (Lambdas, Streams, Multithreading, JDBC).
- Apply concepts together in end-to-end console mini-projects.

## 3. Java Technology Overview
- **JDK (Java Development Kit):** Full development environment including `javac` compiler, debugger, and tools.
- **JRE (Java Runtime Environment):** Runtime libraries and JVM required to execute Java applications.
- **JVM (Java Virtual Machine):** Executes compiled `.class` bytecode, enabling Java's *"Write Once, Run Anywhere"* portability.
- **Execution Flow:** `.java` (Source Code) → `javac` → `.class` (Bytecode) → `java` (JVM Execution).
- **Java 17 Compatibility Status:** The target learning version is **Java 17 (LTS)**. All **33 standalone Java programs** (32 topic practice programs + 1 Inventory Management System mini-project) compile cleanly with `javac --release 17`. The IntelliJ IDEA configuration (`.idea/misc.xml`) currently references **JDK 25** (`languageLevel="JDK_25"`, `project-jdk-name="25"`), and JDK 17 is not installed on this machine, so runtime testing on an actual JDK 17 installation has not been performed.

## 4. Complete Folder Structure

```text
java-basic/
├── 01-Java-Fundamentals/
│   ├── 01-Introduction/
│   ├── 02-JDK-JRE-JVM/
│   ├── 03-Variables/
│   ├── 04-Data-Types/
│   ├── 05-User-Input/
│   ├── 06-Operators/
│   └── 07-Type-Casting/
├── 02-Conditions/
│   ├── 01-If/
│   ├── 02-If-Else/
│   ├── 03-Else-If/
│   ├── 04-Nested-If/
│   └── 05-Switch/
├── 03-Loops/
│   ├── 01-For-Loop/
│   ├── 02-While-Loop/
│   ├── 03-Do-While/
│   ├── 04-Nested-Loops/
│   └── 05-Break-and-Continue/
├── 04-Patterns/
│   ├── 01-Star-Patterns/
│   ├── 02-Number-Patterns/
│   ├── 03-Character-Patterns/
│   ├── 04-Pyramid-Patterns/
│   └── 05-Advanced-Patterns/
├── 05-Methods/
│   ├── 01-Method-Basics/
│   ├── 02-Parameters-and-Arguments/
│   ├── 03-Return-Types/
│   ├── 04-Method-Overloading/
│   └── 05-Recursion/
├── 06-Arrays/
│   ├── 01-One-Dimensional/
│   ├── 02-Two-Dimensional/
│   ├── 03-Array-Operations/
│   └── 04-Array-Problems/
├── 07-Strings/
│   ├── 01-String-Basics/
│   ├── 02-String-Methods/
│   ├── 03-StringBuilder/
│   ├── 04-StringBuffer/
│   └── 05-String-Problems/
├── 08-OOP/
│   ├── 01-Classes-and-Objects/
│   ├── 02-Constructors/
│   ├── 03-Encapsulation/
│   ├── 04-Inheritance/
│   ├── 05-Polymorphism/
│   ├── 06-Abstraction/
│   ├── 07-Interfaces/
│   └── 08-Relationships/
├── 09-Collections/
│   ├── 01-ArrayList/
│   ├── 02-LinkedList/
│   ├── 03-HashSet/
│   ├── 04-HashMap/
│   ├── 05-Queue/
│   ├── 06-Stack/
│   ├── 07-Generics/
│   └── 08-Collections-Framework/
├── 10-Exception-Handling/
│   ├── 01-Try-Catch/
│   ├── 02-Finally/
│   ├── 03-Throw-and-Throws/
│   └── 04-Custom-Exceptions/
├── 11-File-Handling/
│   ├── 01-File-Class/
│   ├── 02-Reading-Files/
│   ├── 03-Writing-Files/
│   └── 04-Serialization/
├── 12-Java-Advanced/
│   ├── 01-Lambda-Expressions/
│   ├── 02-Stream-API/
│   ├── 03-Multithreading/
│   ├── 04-Executor-Framework/
│   ├── 05-Annotations/
│   └── 06-JDBC-Basics/
├── 13-Mini-Projects/
│   ├── 01-Calculator/
│   ├── 02-Student-Management-System/
│   ├── 03-Banking-Management-System/
│   ├── 04-Library-Management-System/
│   └── 05-Inventory-Management-System/
├── 14-Notes-and-Resources/
│   ├── Java-Notes/
│   ├── Interview-Questions/
│   └── Common-Mistakes/
├── java-basic.iml
├── README.md
└── .gitignore
```

## 5. Java Learning Roadmap & Recommended Order
1. **Complete Core Control Flow:** `01-Java-Fundamentals`, `02-Conditions`, and `03-Loops` (`while`, `do-while`, `switch`, `break`/`continue`, and type casting)
2. **Nested Loop Logic:** `04-Patterns` (star, number, character, and pyramid patterns)
3. **Modularity:** `05-Methods` (parameters, return types, overloading, recursion)
4. **Core Data Structures:** `06-Arrays` and `07-Strings` (1D/2D arrays, searching/sorting, `StringBuilder`)
5. **Object-Oriented Programming:** `08-OOP` (classes, constructors, encapsulation, inheritance, polymorphism, abstraction, interfaces)
6. **Robustness & Standard Library:** `10-Exception-Handling` and `09-Collections` (including `Generics`)
7. **Persistence:** `11-File-Handling` (upgrade console projects with file I/O)
8. **Modern & Advanced Java:** `12-Java-Advanced` (Lambdas, Stream API, Multithreading, Executors, Annotations, JDBC)
9. **Applied Portfolio & Revision:** `13-Mini-Projects` and `14-Notes-and-Resources`

## 6. Programming Practice Topics
- **Fundamentals (`01-Java-Fundamentals/`):** Variables, user input with `Scanner`, arithmetic, unary (`++`/`--`), and compound assignment (`+=`, `-=`, `*=`, `/=`, `%=`) operators.
- **Decision Making (`02-Conditions/`):** `if-else`, `else-if` ladders, leap year checks, divisibility, number comparisons.
- **Iteration (`03-Loops/`):** `for` loops, arithmetic progressions, decreasing sequences, even numbers, multiplication tables.
- **Problem Solving (`04-Patterns/` – `07-Strings/`):** Nested loop patterns, reusable methods, recursion, array algorithms, and string manipulation.

## 7. OOP Learning Roadmap
- **Classes & Objects:** Modeling real-world entities with state and behavior.
- **Constructors:** Default, parameterized, and overloaded constructors.
- **Encapsulation:** Protecting fields with `private` access and controlled getters/setters.
- **Inheritance & Polymorphism:** Code reuse via `extends`, `@Override`, and dynamic method dispatch.
- **Abstraction & Interfaces:** Designing contracts with `abstract` classes and `interface` definitions.
- **Relationships:** Distinguishing IS-A (inheritance) vs. HAS-A (association, aggregation, composition).

## 8. Collections Framework Roadmap
- **Lists (`ArrayList`, `LinkedList`):** Ordered, indexable collections.
- **Sets (`HashSet`):** Uniqueness and fast membership checks.
- **Maps (`HashMap`):** Key-value associations and frequency maps.
- **Queues & Stacks:** FIFO, priority queues, and LIFO structures.
- **Generics & Utilities:** Type-safe collections, `Comparable`, `Comparator`, and `Collections` helpers.

## 9. Exception Handling
- Handling runtime failures cleanly using `try-catch`, `finally`, and `try-with-resources`.
- Distinguishing checked vs. unchecked exceptions, `throw` vs. `throws`, and writing custom domain exceptions.

## 10. File Handling
- Working with `File` and NIO `Path`/`Files`.
- Reading and writing text/binary streams (`BufferedReader`, `BufferedWriter`).
- Persisting Java objects with `Serializable`.

## 11. Advanced Java Concepts
- **Functional Programming:** Lambda expressions and the Stream API (`filter`, `map`, `reduce`, `collect`).
- **Concurrency:** `Thread`, `Runnable`, synchronization, and `ExecutorService`.
- **Metadata & Databases:** Custom annotations and JDBC fundamentals.

## 12. Mini-Project Roadmap
- `01-Calculator/` — Menu-driven console calculator _(Planned)_
- `02-Student-Management-System/` — Student CRUD management _(Planned)_
- `03-Banking-Management-System/` — Account & transaction simulation _(Planned)_
- `04-Library-Management-System/` — Book catalog & issue/return tracker _(Planned)_
- `05-Inventory-Management-System/` — Product stock, purchases, shipping/sales, profit & loss, and date-range reporting _(Implemented)_

## 13. How to Run Java Programs

### Using the Command Line (`javac` & `java`)
Navigate to the folder containing the `.java` file, compile it, and run the class:

```powershell
# Example: Run a fundamentals program
cd 01-Java-Fundamentals/05-User-Input
javac AreaofCircle.java
java AreaofCircle
```

```powershell
# Example: Run the Inventory Management System mini-project
cd 13-Mini-Projects/05-Inventory-Management-System
javac InventoryManagementSystem.java
java InventoryManagementSystem
```

### Using IntelliJ IDEA
1. Open the `java-basic` folder in IntelliJ IDEA.
2. Right-click any `.java` file with a `main` method and select **Run**.

## 14. Learning Progress Tracker

| # | Topic | Status | Programs |
|---|-------|--------|----------|
| 01 | [Java Fundamentals](01-Java-Fundamentals/README.md) | In Progress | 17 |
| 02 | [Conditions](02-Conditions/README.md) | In Progress | 8 |
| 03 | [Loops](03-Loops/README.md) | In Progress | 7 |
| 04 | [Patterns](04-Patterns/README.md) | Not Started | 0 |
| 05 | [Methods](05-Methods/README.md) | Not Started | 0 |
| 06 | [Arrays](06-Arrays/README.md) | Not Started | 0 |
| 07 | [Strings](07-Strings/README.md) | Not Started | 0 |
| 08 | [OOP](08-OOP/README.md) | Not Started | 0 |
| 09 | [Collections](09-Collections/README.md) | Not Started | 0 |
| 10 | [Exception Handling](10-Exception-Handling/README.md) | Not Started | 0 |
| 11 | [File Handling](11-File-Handling/README.md) | Not Started | 0 |
| 12 | [Java Advanced](12-Java-Advanced/README.md) | Not Started | 0 |
| 13 | [Mini-Projects](13-Mini-Projects/README.md) | In Progress | 1 |
| 14 | [Notes & Resources](14-Notes-and-Resources/README.md) | Not Started | 0 |

**Total Existing Programs:** 33

## 15. Future Learning Goals
- Complete `while`, `do-while`, `switch`, and nested loop exercises.
- Build out `04-Patterns` through `07-Strings` for Data Structures & Algorithms readiness.
- Implement dedicated OOP, Collections, Exception Handling, and File I/O examples.
- Build the remaining 4 console mini-projects and add file/database persistence.
- Prepare core Java notes and interview Q&A in `14-Notes-and-Resources/`.

## 16. Resolved Audit Findings
The following issues from an earlier review have been corrected. Some program file names have since been clarified.

### Logic & Output Issues
- `02-Conditions/02-If-Else/CheckLeapYear.java`: Only checks `year % 4 == 0`; needs Gregorian century rules (`(year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)`).
- `02-Conditions/03-Else-If/LargestofThreeNumbers.java`: Strict `>` comparisons fail on ties (e.g., `10, 10, 5` prints `"Number is equal"`; `5, 10, 10` prints nothing). Use `>=` comparisons.
- `01-Java-Fundamentals/05-User-Input/ReverseNumber.java`: Swaps 3 separate numbers rather than reversing the digits of a single integer.
- `01-Java-Fundamentals/05-User-Input/SimpleInterest.java`: Uses integer division `(p * r * t) / 100`, truncating fractional interest.
- `01-Java-Fundamentals/05-User-Input/Percentage.java`: Hardcodes `250f` max marks without noting 50 marks per subject in the prompt.
- `03-Loops/01-For-Loop/Table.java`: Header prints `"Table of 10"`, while the loops print multiples of `17`.
- `03-Loops/01-For-Loop/nNumber.java`: Missing space after `n - i`, concatenating adjacent numbers.
- `01-Java-Fundamentals/06-Operators/ShoppingDiscount.java`: Missing space in `"Final price" + price`, and no guard for `price < 200`.
- `01-Java-Fundamentals/06-Operators/BankBalance.java`: Contains mojibake (`â‚¹`) from encoding mismatch of `₹`.

### Naming & Code Hygiene
- `01-Java-Fundamentals/06-Operators/BasicRelationOperators.java`: Demonstrates compound assignment (`+=`, `-=`, `*=`, `/=`, `%=`), not relational operators (`==`, `!=`, `<`, `>`).
- `01-Java-Fundamentals/05-User-Input/ConvertMinutes.java`: Converts **seconds** (not minutes) into hours, minutes, and seconds.
- `03-Loops/01-For-Loop/nNumber.java` & `AP.java`: Non-standard/vague class names (`nNumber`, `AP`).
- Unused imports in `EligibletoVote.java` (`SortedMap`), `AverageOfThreeNumbers.java` (`SortedMap`), and `BankBalance.java` (`Scanner`).
- Unclosed `Scanner` instances in `ShoppingDiscount.java`, `AP.java`, `EvenNumbers.java`, and `nNumber.java`.
- `03-Loops/01-For-Loop/PrintNumbers.java`: Uses `public static void main()` (requires JDK 21+).

### Future Extension (`InventoryManagementSystem.java`)
- Add file persistence (`11-File-Handling`) so products/transactions survive program exit.
