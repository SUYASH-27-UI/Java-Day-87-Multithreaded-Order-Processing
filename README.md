# Java-Day-87-Multithreaded-Order-Processing
# Java Day 87 – Multithreaded Order Processing System

## Description
A Java application that processes multiple customer orders concurrently using a fixed thread pool. It manages shared product inventory safely using ConcurrentHashMap.

## File
- `Main.java`

## Concepts Used
- Multithreading
- ExecutorService
- Callable and Future
- ConcurrentHashMap
- Thread Safety
- Exception Handling

## How to Compile
```bash
javac Main.java
```

## How to Run
```bash
java Main
```

## Features
- Processes multiple orders using worker threads.
- Checks product availability.
- Updates inventory safely.
- Rejects orders when stock is insufficient.
- Displays order results and remaining stock.

## Learning Outcome
Learned how to execute tasks concurrently and safely manage shared inventory data in Java.

## Note
This is an in-memory simulation. Inventory resets whenever the program is restarted.
