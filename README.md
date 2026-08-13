# smplminidil

A simple, custom-built language interpreter written in Java. Developed as a university course project to understand programming language implementation and interpreter concepts.

## How It Works
The execution process runs in three main steps:
1. **Lexer:** Scans raw `.min` scripts and converts character streams into tokens.
2. **Parser:** Validates syntax rules and constructs an Abstract Syntax Tree (AST).
3. **Interpreter:** Traverses the AST to execute statements and handle variable scopes in memory.

## Features
- Variable declarations and basic scope management
- Arithmetic and logical expressions
- `if` / `else` conditional execution
- `for` and `while` loop controls
- Console output using `print`

## How to Run
Requires JDK 11 or higher. No third-party dependencies are needed.

1. Compile all Java source files:
```bash
javac edu/ceng/smplminidil/*.java
