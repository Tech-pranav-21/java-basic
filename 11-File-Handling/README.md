# 11 - File Handling

**Learning Status:** Not Started

## 1. Topic Introduction
File handling enables Java applications to persist data to disk, read configuration or input files, write logs/reports, and serialize objects.

## 2. Concepts to Learn
- `java.io.File` and `java.nio.file.Files` / `Path`
- Byte streams (`FileInputStream`, `FileOutputStream`) vs. character streams (`FileReader`, `FileWriter`)
- Buffered I/O (`BufferedReader`, `BufferedWriter`)
- `try-with-resources` for automatic stream closing
- Object serialization (`Serializable`, `ObjectOutputStream`, `ObjectInputStream`)

## 3. Important Subtopics
- `01-File-Class/` — Creating, inspecting, and deleting files/directories
- `02-Reading-Files/` — Line-by-line and buffered file reading
- `03-Writing-Files/` — Writing and appending text to files
- `04-Serialization/` — Saving and restoring Java objects

## 4. Expected Learning Outcomes
- Read and write text/binary files reliably using `java.io` and `java.nio.file`.
- Manage stream lifecycles safely and persist/restore objects with serialization.

## 5. Suggested Practice Exercises
1. Create a file, check its metadata (size, path, permissions), and write text to it.
2. Read a text file and count lines, words, and characters.
3. Serialize and deserialize a `Student` object to/from a `.ser` file.

## 6. Related Java Programs
_No programs added yet._
