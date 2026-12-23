# 09 - Collections Framework

**Learning Status:** Not Started

## 1. Topic Introduction
The Java Collections Framework provides reusable data structures and algorithms (`List`, `Set`, `Queue`, `Map`) to store, retrieve, and manipulate groups of objects efficiently.

## 2. Concepts to Learn
- Collection hierarchy (`Iterable` → `Collection` → `List`, `Set`, `Queue`, plus `Map`)
- `ArrayList` vs. `LinkedList` performance characteristics
- `HashSet`, `LinkedHashSet`, `TreeSet` uniqueness and ordering
- `HashMap`, `LinkedHashMap`, `TreeMap` key-value storage
- `Queue` (`PriorityQueue`, `ArrayDeque`) and `Stack` / `Deque`
- Generics (`<T>`), type safety, `Comparable` vs. `Comparator`

## 3. Important Subtopics
- `01-ArrayList/` — Dynamic arrays and common list operations
- `02-LinkedList/` — Doubly-linked list and deque operations
- `03-HashSet/` — Unique element storage and set operations
- `04-HashMap/` — Key-value lookups and frequency counting
- `05-Queue/` — FIFO and priority-based processing
- `06-Stack/` — LIFO operations and expression evaluation
- `07-Generics/` — Generic classes, methods, and bounded types
- `08-Collections-Framework/` — `Collections.sort()`, iterators, and comparators

## 4. Expected Learning Outcomes
- Select the right collection (`List`, `Set`, `Queue`, `Map`) based on ordering, uniqueness, and lookup needs.
- Write type-safe generic code and sort custom objects with `Comparable` and `Comparator`.

## 5. Suggested Practice Exercises
1. Count word or character frequencies in a string using `HashMap`.
2. Remove duplicates from a `List` using `HashSet`.
3. Sort a list of custom `Student` objects by GPA and name using `Comparator`.
4. Check balanced parentheses using `Stack` or `ArrayDeque`.

## 6. Related Java Programs
_No dedicated standalone Collections programs added yet._ (Note: `ArrayList` is used in [`13-Mini-Projects/05-Inventory-Management-System/InventoryManagementSystem.java`](../13-Mini-Projects/05-Inventory-Management-System/InventoryManagementSystem.java).)
