# Java Programming Practice

A collection of Java practice programs, problem statements, notes, and mini-projects organized by day. The repository covers core Java fundamentals through object-oriented programming, collections, exception handling, strings, arrays, recursion, and socket programming.

## Repository Structure

```text
Java-Program-PRactice/
├── Day2/
│   ├── program.txt
│   ├── Statements.docx
│   └── Problem 5 Explanation img.png
├── Day3/
│   ├── notes.txt
│   └── day2.docx
├── Day-15/
│   ├── Day-15.txt
│   ├── Stud.java
│   ├── Stud.class
│   ├── College/
│   │   ├── Student.java
│   │   ├── Student.class
│   │   └── Staff.java
│   └── Stream/
│       ├── chatClient.java
│       ├── chatClient.class
│       ├── chatServer.java
│       └── chatServer.class
├── Day 6.txt
├── Day7.txt
├── Day8.txt
├── Day-9.txt
├── Day10.txt
├── Day-11.txt
├── Day-12.txt
├── Day13.txt
├── Day-13 Refference.jpg
├── Day14.txt
├── Day5.txt
├── day4.txt
├── .gitignore
└── README.md
```

## Day-by-Day Overview

| Day | Topics & Programs |
| --- | --- |
| **Day 2** | Ternary operator, `if` / `if-else` / nested `if`, `switch`, `while`, `do-while`. Practice problems include divisibility and quotient parity, shopping-festival discount calculator, Kaprekar-style number verification, happy number ("Endless Energy Machine"), and the prisoner's escape / perfect-squares problem. Includes a visual explanation of the prisoner problem. |
| **Day 3** | `break`, `continue`, and labeled loops. Practice documents cover a monthly savings challenge and a "Secret Number Auction" based on digit sums. |
| **Day 4** | Reverse a number, prime-number check, and Adam number check. |
| **Day 5** | Menu-driven program for Adam number, reverse number, prime number, and happy number; recursive reverse; Fibonacci series with and without memoization. |
| **Day 6** | Arrays: lucky-number sum based on digits, minimum and maximum, second maximum, and k-th largest element. |
| **Day 7** | Rainwater trapping using brute force, prefix/suffix arrays, and the two-pointer O(1)-space approach; moving all zeroes to the end. |
| **Day 8** | Majority element ("Secret Voting Investigation"), upper/lower triangular matrix sums, matrix transpose ("Museum's Rotating Display"), number of islands with 4-direction and 8-direction connectivity, and an initial rotten-oranges implementation. |
| **Day 9** | Rotten oranges, railway cargo loading (minimum capacity within D days), spiral matrix traversal, palindrome checks (reverse string and two pointers), character-classification report, and first non-repeating character. |
| **Day 10** | Decoding expanded strings such as `abc12def2`, anagram check, pangram check, and lexicographically smallest palindrome arrangement. |
| **Day 11** | Classes and objects, electricity billing system, constructors, `static`, and method overloading with a manufacturing cost estimator. |
| **Day 12** | Constructor overloading, courier booking system, inheritance, `super`, method overriding, `final` keyword demonstration, employee transportation allowance, and multilevel inheritance with a student certification system. |
| **Day 13** | Upcasting and downcasting, abstract classes, interfaces, and implementing multiple interfaces. Includes a Java Collections Framework hierarchy reference image. |
| **Day 14** | `try` / `catch` with `ArithmeticException` and `InputMismatchException`, custom exceptions, flight reservation system, and industrial machine safety monitoring. |
| **Day 15** | Wrapper classes and conversions (`Integer`, `Double`, `parseInt`, `valueOf`, `toString`), command-line arguments, linear search, packages (`College.Student` and `College.Staff`), and a socket-based client-server chat application. |

## How to Run

### Run a Java source file

```bash
cd Day-15
javac College/Student.java Stud.java
java Stud
```

### Run the Day 15 chat application

Start the server first, then the client in a second terminal:

```bash
# Terminal 1
cd Day-15/Stream
javac chatServer.java
java chatServer
```

```bash
# Terminal 2
cd Day-15/Stream
javac chatClient.java
java chatClient
```

Type a message in the client, and type `end` to exit the chat loop.

### Run programs stored in `.txt` files

Most practice programs are stored as text notes. Copy the Java code from a `.txt` file into a file named after its public/package class (for example, `Main.java`), then run:

```bash
javac Main.java
java Main
```

Some programs read input from `Scanner`, while others accept command-line arguments.

## Notes

- Files are ordered by practice day rather than alphabetically.
- Several examples intentionally demonstrate compiler errors or incomplete implementations for learning purposes (for example, the `final` class inheritance example in `Day13.txt`).
- The `Day-15` folder contains both `.java` source files and compiled `.class` files.
- `Day2/Statements.docx` and `Day3/day2.docx` contain problem statements and solutions in document form.

## Skills Practiced

- Java syntax, input/output, operators, conditionals, and loops
- Arrays, 2D arrays, matrix operations, searching, and two-pointer techniques
- Recursion, memoization, and problem-solving patterns
- Strings, frequency counting, anagrams, palindromes, and encoding/decoding
- Object-oriented programming: classes, objects, constructors, inheritance, polymorphism, abstract classes, and interfaces
- Exception handling and custom checked exceptions
- Wrapper classes, type conversions, packages, and access modifiers
- Networking basics with sockets, streams, and client-server communication
