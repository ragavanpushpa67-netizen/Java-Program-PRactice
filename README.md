# Java Programming Practice

A day-by-day collection of Java practice programs, problem statements, notes, and mini-projects. The repository covers core Java fundamentals through arrays, strings, recursion, matrices, object-oriented programming, exception handling, wrapper classes, packages, and socket programming.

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
├── day4.txt
├── Day5.txt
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
├── .gitignore
└── README.md
```

## Day-by-Day Program Analysis

### Day 2 — Operators, Conditionals, and Loops

**Files:** `Day2/program.txt`, `Day2/Statements.docx`, `Day2/Problem 5 Explanation img.png`

`program.txt`:
- **Largest of Three Numbers (Ternary Operator)** — finds the largest of three inputs using nested conditional operators.
- **Divisible by 3 and 5 (`if` Statement)** — prints `Hi` when divisible by 3 and `Hello` when divisible by 5.
- **Even or Odd (`if-else`)** — determines parity using `(n / 2) * 2 == n`.
- **Divisibility and Quotient Parity (Nested `if`)** — checks whether the first number is divisible by the second, then prints the quotient and whether it is even or odd.
- **Switch Fall-Through Demonstration** — omits `break` statements to show fall-through execution across `case` labels.
- **While Loop and Integer Overflow** — increments an `int` while `i != 0`; demonstrates eventual overflow back to `0`.
- **Do-While with Break** — nested `while` / `do-while` control-flow example that prints `1 2 4 5 6 7 8`.

`Statements.docx`:
- **The Dividing Competition** — divisibility check with quotient parity classification.
- **The Shopping Festival** — discount calculator using slabs: no discount below 1000, 10% for 1000–4999, 20% for 5000–9999, and 30% for 10000 and above.
- **The Secret Research Laboratory (Kaprekar Number Check)** — squares the number, splits the result into left and right parts with the right part containing the same number of digits as the original number, and checks whether the two parts add up to the original number.
- **The Endless Energy Machine (Happy Number Check)** — repeatedly replaces the number with the sum of the squares of its digits; prints `Stable` if it reaches 1, otherwise `Unstable`.
- **The Prisoner's Escape Challenge (Perfect Squares)** — a corridor of lockable cells is toggled by guards; only perfect-square-numbered cells remain unlocked. Prints the unlocked cells and their count. The accompanying image explains the process for `N = 10`.

### Day 3 — Jump Statements and Loop-Based Problems

**Files:** `Day3/notes.txt`, `Day3/day2.docx`

`notes.txt`:
- **Break Statement Outside a Loop (Compile Error)** — demonstrates that `break` must be inside a loop or `switch`.
- **Continue Statement** — prints numbers from 1 to 6 while skipping 3.
- **Labeled Break in Nested Loops** — uses a label to exit both loops; prints `1 1`.

`day2.docx`:
- **The Monthly Savings Challenge** — arithmetic-progression savings: given initial amount, daily increment, and days, calculates total savings and the amount deposited on the final day using a loop.
- **The Secret Number Auction** — finds the number in a given range whose digits have the highest sum; ties are resolved by choosing the smallest number.

### Day 4 — Number-Based Logic

**File:** `day4.txt`

- **Reverse a Number (Constant Extra Space)** — reverses an integer using digit extraction (`% 10`) and division (`/ 10`); labeled as a space-complexity example.
- **Prime Number Check with Divisor Listing** — tests divisors from 2 up to `sqrt(n)`, prints divisors found, and reports whether the number is prime or not.
- **Adam Number Check** — checks whether `reverse(square(reverse(n))) == square(n)` and prints `Adam Number` or `Not Adam number`.

### Day 5 — Menu-Driven Numbers, Recursion, and Memoization

**File:** `Day5.txt`

- **Menu-Driven Number Operations** — a `do-while` menu with `switch` supporting Adam's number, reverse number, prime number, and happy number.
- **Reverse a Number Using Recursion** — recursive digit reversal with a static accumulator.
- **Fibonacci Series Using Recursion** — prints the first `n` Fibonacci numbers using the recursive relation.
- **Fibonacci Series Using Memoization** — recursive Fibonacci with a fixed-size cache (`int[10]`) to avoid repeated calculations for small inputs.

### Day 6 — Array Operations

**File:** `Day 6.txt`

- **Lucky Number — Last Digit Match** — sums array elements whose last digit equals the lucky digit.
- **Lucky Number — Contains Digit** — sums array elements that contain the lucky digit anywhere in the number.
- **Minimum and Maximum in an Array** — linear scan to find both extremes.
- **Second Maximum in an Array** — two implementations: one finds the maximum index and scans again excluding it; the other tracks the largest and second-largest values in one pass.
- **K-th Largest Element** — repeatedly selects the next largest element `k` times and prints the result.

### Day 7 — Rainwater Trapping and Moving Zeroes

**File:** `Day7.txt`

- **Rainwater Trapping — Brute Force (`O(n²)`)** — for each index, scans left and right to find maximum heights, prints water trapped at each position, and prints the total.
- **Rainwater Trapping — Prefix/Suffix Arrays (`O(n)` time, `O(n)` space)** — precomputes left and right maximum arrays and sums trapped water in one pass.
- **Rainwater Trapping — Two-Pointer Approach (`O(n)` time, `O(1)` space)** — moves pointers from both ends while maintaining left and right maximum heights.
- **Move Zeroes to End** — stable two-pointer algorithm that shifts non-zero elements forward and leaves zeroes at the end.

### Day 8 — Majority, Matrices, Islands, and Grid Simulation

**File:** `Day8.txt`

- **The Secret Voting Investigation — Majority Element** — finds the candidate with strictly more than half of all votes; prints `No Majority` if none exists. Implemented with a frequency array indexed by candidate ID.
- **Matrix — Sum of Upper and Lower Triangular Elements** — sums elements above and below the main diagonal separately (diagonal excluded).
- **The Museum's Rotating Display — Matrix Transpose** — converts an `R × C` matrix into a `C × R` matrix by printing columns as rows.
- **The Ocean Exploration Mission — Number of Islands (4-Direction)** — counts connected groups of `1`s using DFS with horizontal and vertical neighbors only.
- **Number of Islands — 8-Direction Variant** — same island-counting problem, but diagonal neighbors are also treated as connected.
- **Rotten Oranges — Initial/Incomplete Version** — early draft of the round-based rotting simulation; the completed working version is in `Day-9.txt`.

### Day 9 — Grid, Greedy, Matrix, and String Problems

**File:** `Day-9.txt`

- **Rotten Oranges** — minimum number of minutes until all fresh oranges rot, or `-1` if impossible; processes rot levels round by round.
- **The Railway Cargo Loading Challenge — Minimum Ship Capacity in D Days** — finds the smallest capacity that can transport containers in order within `D` days. Implemented with a greedy check and linear capacity increment; expected optimal approach is binary search over capacity.
- **Spiral Matrix Traversal** — prints matrix elements in clockwise spiral order using four boundaries.
- **Palindrome String Check (Reversed-String Method)** — builds the reversed string and compares characters (`O(n)` time, `O(n)` extra space).
- **Palindrome String Check (Two-Pointer Method)** — compares characters from both ends (`O(n)` time, `O(1)` extra space).
- **The Secret Communication Analysis** — counts uppercase letters, lowercase letters, digits, spaces, and special characters in a line of text.
- **The Unique Product Identification — First Non-Repeating Character** — prints the first character that appears exactly once and its zero-based index, or `-1` if none exists. Two similar versions are included; the second is marked `//2pro`.

### Day 10 — String Manipulation

**File:** `Day10.txt`

- **String Decoder / Run-Length Expansion** — expands a string containing multi-digit repetition counts, for example `abc12def2` becomes `abc` repeated 12 times followed by `def` repeated twice.
- **Anagram Check** — frequency-array check intended to verify whether two strings contain the same characters with the same frequencies. *Review note:* the current code decrements `a.charAt(i)` twice instead of decrementing `b.charAt(i)`, so it accepts any two strings of equal length.
- **Pangram Check** — checks whether all 26 lowercase letters appear. *Review note:* space handling occurs after indexing the frequency array, which can cause an out-of-bounds error for inputs containing spaces.
- **Lexicographically Smallest Palindromic Permutation** — two versions: the first checks whether a palindrome permutation is possible (at most one character has an odd frequency); the second constructs the lexicographically smallest palindrome by placing half of each character's frequency on both sides and adding the optional middle character.
- Section `5)` is an empty placeholder.

### Day 11 — Classes, Objects, Constructors, Static, and Method Overloading

**File:** `Day-11.txt`

- **Class and Object — Odd/Even Checker** — `Oddeven` class with an instance variable and a method to check parity.
- **The Smart Electricity Billing System** — `Electricbill` class using `setDetails()`, `calculateBill()`, and `displayBill()`. The billing logic uses slabs; the shown student version handles up to 200 units, while the reference version immediately after it includes the complete slab calculation.
- **Constructor-Based Electricity Bill** — parameterized constructor initializes consumer details, with a `calculateBill()` method for the complete slab calculation.
- **`static` Keyword — Utility Method Call** — `Sample` calls the static method `Sample1.displayBill()` to read input and display a bill.
- **The Intelligent Manufacturing Cost Estimator (Method Overloading)** — overloaded `calculateCost()` methods for a square (`int side`), rectangle (`int length, breadth`), and circle (`double radius`), with material rates selected by `getMaterialRate()` and circle area using `Math.PI`. Implemented using the helper class name `Sample`.

### Day 12 — Constructors and Inheritance

**File:** `Day-12.txt`

- **Constructor Overloading — Bank Balance** — `Bank` class with a default constructor (`balance = 0`) and a parameterized constructor, selected using a menu choice.
- **The International Courier Booking System** — overloaded constructors for regular booking, express delivery, and insured delivery. Charge calculation uses weight, optional express charge, and optional 2% insurance of declared value. Implemented in a class named `Bank`.
- **Single Inheritance — Circle and Rectangle** — `Rect` extends `Circle`; reuses inherited radius area and adds rectangle area via `length × breadth`.
- **`super` Keyword — Constructor Chaining** — `Rect(r, l, b)` calls `super(r)` to initialize the parent radius before setting its own dimensions.
- **Method Overriding** — `Rect.print()` overrides `Circle.print()`, calls `super.print()`, and then prints rectangle area.
- **`final` Keyword — Inheritance Restriction Demo** — attempts to extend a `final` class; produces compile-time errors (`cannot inherit from final Circle`, plus a public-class filename error).
- **The Employee Transportation Allowance System** — single inheritance from `Employee` to `TransportEmployee`; allowance is 5% for distance ≤ 10 km, 10% for ≤ 30 km, and 15% for > 30 km; displays final salary.
- **The International Student Certification System** — multilevel inheritance `Student → AcademicRecord → Certification`; calculates total and average, then awards Gold (≥ 85), Silver (≥ 70), Bronze (≥ 50), or `Not Eligible`, with any subject mark below 40 making the student ineligible.
- Section `9)` is an empty placeholder.

### Day 13 — Upcasting, Abstract Classes, Interfaces, and Collections Reference

**Files:** `Day13.txt`, `Day-13 Refference.jpg`

- **Upcasting and Downcasting** — assigns a `Rect` object to a `Circle` reference (`Circle r1 = new Rect()`) and downcasts it back (`Rect r2 = (Rect) r1`); demonstrates dynamic method dispatch and access to subclass methods.
- **Abstract Class — Polygon and Rectangle** — abstract class `Polygon` with abstract `area()` and `volume()` methods; `Rectangle` implements both. The method named `volume()` actually computes perimeter (`2 × side1 + 2 × side2`).
- **Interfaces — Vehicle and Electric Vehicle** — `Bike` implements both `Vechicle` and `Electric_Vechicle` (as spelled in the file); a menu selects engine type or power capacity display.
- **Multiple Interfaces — Academic and Sports** — `Student` is intended to implement both interfaces. *Review note:* the method is misspelled `m99edals` instead of `medals`, so this version does not satisfy the `Sports` interface.
- **Interface Reference with Downcasting — Student Record** — creates a `Student` through an `Academic` interface reference, downcasts to `Student` to call `print()`, calculates total/average, and optionally shows sports medals through the `Sports` interface.
- **Java Collections Framework Hierarchy Reference Image** — `Day-13 Refference.jpg` shows the interfaces and classes of the Collection Framework (`Iterable`, `Collection`, `List`, `Queue`, `Set`, `Map`, `ArrayList`, `LinkedList`, `HashSet`, `TreeSet`, `HashMap`, etc.). It is included as a reference chart for the collections topic.

### Day 14 — Exception Handling and Custom Exceptions

**File:** `Day14.txt`

- **Try-Catch — Division by Zero and Invalid Input** — catches `ArithmeticException` and `InputMismatchException` and prints user-friendly messages.
- **Custom Checked Exception — Sum Greater Than 500** — defines `Add_Excep extends Exception`; `main` declares `throws Add_Excep` and throws it when the sum of two numbers exceeds 500.
- **Custom Checked Exception — Mark Validation** — validates three marks between 0 and 100; throws `Add_Excep` if any value is invalid, otherwise prints the total.
- **The International Flight Reservation System** — custom exceptions `InvalidAgeException`, `InvalidSeatQuantityException`, and `InsufficientSeatsException`; validates age ≥ 18, seats between 1 and 6, and seat availability; updates revenue, successful bookings, and failed bookings only on valid reservations. *Review note:* the exception class definitions are not included in `Day14.txt` and must be provided separately for compilation.
- **The Industrial Machine Safety Monitoring System** — checks temperature ≤ 100, pressure ≤ 200, and voltage between 180 and 250 in that order; prints `Cycle Closed` for each cycle, reports success or the first failed condition, and counts successful cycles, failed cycles, and products manufactured (50 per successful cycle). *Review note:* the implementation uses separate exception classes rather than the specified common `MachineException` hierarchy, and prints `Cycle Closed` before validation instead of using a `finally` block.
- Section `6)` is an empty placeholder.

### Day 15 — Wrapper Classes, Packages, and Socket Programming

**Folder:** `Day-15/`

`Day-15.txt`:
- **Wrapper Class Construction (Deprecated)** — `new Integer(int)` and `new Integer(String)`; illustrates boxing and prints the resulting values with a compiler deprecation warning.
- **Unboxing with `intValue()`** — converts an `Integer` back to an `int`.
- **Number-to-String Conversion** — uses `Integer.toString(int)` and `Double.toString(double)`; verifies the result type with `getClass().getSimpleName()`.
- **Command-Line Argument Sum** — sums integer values supplied through `args`; for example, `10 20 300` produces `330`.
- **Wrapper Class `Integer.valueOf(String)`** — converts the string `"123"` into an `Integer`.
- **Linear Search in an Array** — finds a key in an integer array and prints its 1-based position, or `Not Fount` when absent.

`College` package:
- **Student.java** — `package College;` with `roll`, `name`, and `average` fields, a parameterized constructor, and a method to print student details. *Review note:* `print()` is declared `static` while accessing instance fields, so it must be made an instance method before compiling.
- **Staff.java** — `package College;` with static `id` and `name` fields, a constructor, and a `display()` method. *Review note:* it prints the name using the label `Staff Id:` instead of `Staff Name:`.
- **Stud.java** — default-package demo that imports `College.*`, creates `Student(100, "pushpa", 95.5)`, and calls `print()`.

`Stream` package/folder:
- **chatServer.java** — TCP server on port `1711` using `ServerSocket`, `Socket`, `DataInputStream`, and `PrintStream`; intended to exchange messages with a client until `end` is entered. *Review note:* the main loop condition is inverted (`while (str.equalsIgnoreCase("end"))`); it should loop while the message is **not** `end`.
- **chatClient.java** — TCP client that connects to `InetAddress.getLocalHost()` on port `1711`, sends console messages to the server, prints replies, and exits when `end` is typed or the server closes the connection.

## How to Run

### Compile and run Day 15 demo programs

```bash
cd Day-15
javac College/Student.java Stud.java
java Stud
```

> Note: make `Student.print()` a non-static method before compiling, because it accesses instance fields.

### Run the Day 15 chat application

Start the server first, then start the client in a second terminal:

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

Type messages in the client and enter `end` to stop.

### Run programs stored in `.txt` files

Most practice programs are saved as text notes rather than ready-to-compile source files. Copy the code into a `.java` file whose name matches its class (for example, `Main.java`), then run:

```bash
javac Main.java
java Main
```

Some programs read input with `Scanner`; the command-line argument example expects values after the class name.

## General Notes

- Files are organized by practice day rather than alphabetically.
- Some examples intentionally demonstrate compile-time errors or incomplete implementations for learning purposes.
- `Day-15` contains both Java source files (`.java`) and compiled bytecode files (`.class`).
- The two `.docx` files contain problem statements and solutions in document form.

## Skills Practiced

- Java syntax, input/output, operators, conditionals, and loops
- Arrays, 2D arrays, matrix operations, searching, and two-pointer techniques
- Recursion, memoization, and algorithmic problem-solving
- Strings, frequency counting, anagrams, palindromes, and encoding/decoding
- Object-oriented programming: classes, objects, constructors, inheritance, polymorphism, abstract classes, and interfaces
- Exception handling and custom checked exceptions
- Wrapper classes, type conversions, packages, and access modifiers
- Networking basics with sockets, streams, and client-server communication
