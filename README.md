# Library Management System (Java Console)

A simple console-based Library Management System written in Java. Manage books and members, check books in and out, and search the catalog.

## Features

- Add, remove, list, and search books
- Register, remove, and list members
- Check out and return books
- Sample data preloaded on startup

## Project Structure

```
library-management/
├── src/com/library/
│   ├── Main.java       # Console UI / entry point
│   ├── Library.java    # Core domain logic
│   ├── Book.java       # Book entity
│   └── Member.java     # Member entity
└── README.md
```

## Build and Run

From the `library-management/` directory:

```bash
# Compile
mkdir -p out
javac -d out src/com/library/*.java

# Run
java -cp out com.library.Main
```
