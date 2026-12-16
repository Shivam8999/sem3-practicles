# Slip 10 — IoT Practical Solution (Practical 10: Advanced Python Programs on Raspberry Pi)

## Question

**Slip 10 (`CS-604-MJP` — Page 10, Q.2):**
> Q.2 Write python programs on Pi like:
> a) Print a name 'n' times, where name and n are read from standard input, using for and while loops.
> b) Handle Divided by Zero Exception.
> c) Print current time for 10 times with an interval of10seconds.
> d) Read a fileline byline and print the word count of each line [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 10):**
> Q10. Write, execute, and analyze an interactive Python program on Raspberry Pi to perform:
> a) Print a name 'n' times, where name and n are read from standard input, using for and while loops
> b) Handle Divided-by-Zero and non-numeric value exceptions gracefully using try...except
> c) Print the current system time 10 times with an interval delay of 10 seconds
> d) Read a file line by line and print the word count of each line.

---

## Answer

### 1. Aim
To write, execute, and analyze an interactive Python program on Raspberry Pi covering loop iteration, exception handling (`ZeroDivisionError` and `ValueError`), periodic system time printing, and line-by-line file word counting.

### 2. Software Requirements
- Hardware Platform: Raspberry Pi 4 Model B (Quad-core Cortex-A72).
- Operating System: Raspberry Pi OS (Debian Linux).
- Python Interpreter: Python 3.x (CPython runtime).
- Standard Libraries: `time` (sleep delays), `datetime` (timestamp formatting).
- Sample Data File: `myfile.txt` (text file for line-by-line counting).

### 3. Hardware / Component / Architecture Specification

| Module Function | Input Source | Control Mechanism / Logic | Expected Operational Outcome |
|---|---|---|---|
| `print_name_times()` | `name` (str), `n` (int) | Dual iteration: `for i in range(n)` and `while count < n` | Prints name `n` times under both loop types |
| `handle_division()` | `num1, num2` (floats) | `try...except ZeroDivisionError, ValueError` | Calculates quotient or catches zero division error |
| `print_current_time()` | System Clock RTC | Loop 10 times: `datetime.now() + time.sleep(10)` | Outputs 10 successive timestamps at 10s intervals |
| `file_word_count()` | filename (`myfile.txt`) | Context manager `with open()`; `line.split()` per line | Outputs `'Line X: N words'` for every line in file |
| Main Menu Loop | choice (`1-5`) | Interactive `while` loop with string equality checks | Persistent menu controller with clean termination |

### 4. Procedure / Steps
1. Navigate to working directory and ensure `myfile.txt` is present with sample sentences.
2. Execute the application: `python3 practical_10_python_programs.py`.
3. Select Option 1 (Print Name 'n' Times): Enter name string and integer `n`; verify outputs under both `for` and `while` loops.
4. Select Option 2 (Division with Exception Handling): Test valid division and test `denominator = 0` to verify `ZeroDivisionError` catch without crashing.
5. Select Option 3 (Periodic Timestamp): Observe 10 successive system timestamps outputted at 10-second intervals.
6. Select Option 4 (File Word Count): Enter filename `'myfile.txt'`; verify line-by-line iteration and word counts.
7. Select Option 5: Exit cleanly.

### 5. Program Code (`practical_10_python_programs.py`)

```python
# Slip 10:-
# Write python programs on Pi like:
# a) Print a name 'n' times, where name and n are read from standard input, using for and while loops.
# b) Handle Divided by Zero Exception.
# c) Print current time for 10 times with an interval of 10seconds.
# d) Read a file line by line and print the word count of each line

# All in one Python program

import time
from datetime import datetime

def print_name_times():
    print("\n=== Print Name 'n' Times ===")
    name = input("Enter name: ")
    n = int(input("Enter n: "))

    print("Using for loop:")
    for i in range(n):
        print(name)

    print("Using while loop:")
    count = 0
    while count < n:
        print(name)
        count += 1

def handle_division():
    print("\n=== Division with Exception Handling ===")
    try:
        num1 = float(input("Enter numerator: "))
        num2 = float(input("Enter denominator: "))
        result = num1 / num2
        print(f"Result: {result}")
    except ZeroDivisionError:
        print("Error: Cannot divide by zero!")
    except ValueError:
        print("Error: Please enter valid numbers!")

def print_current_time():
    print("\n=== Current Time (10 times with 10s interval) ===")
    for i in range(10):
        current_time = datetime.now().strftime("%H:%M:%S")
        print(f"Time {i+1}: {current_time}")
        time.sleep(10)

def file_word_count():
    print("\n=== File Word Count ===")
    filename = input("Enter filename: ")

    try:
        with open(filename, 'r', encoding='utf-8') as file:
            line_number = 1
            for line in file:
                words = line.split()
                print(f"Line {line_number}: {len(words)} words")
                line_number += 1
    except FileNotFoundError:
        print("Error: File not found!")
    except Exception as e:
        print(f"Error: {e}")

# Main menu
while True:
    print("\n" + "="*50)
    print("PYTHON PROGRAMS MENU")
    print("="*50)
    print("1. Print Name 'n' Times")
    print("2. Division with Exception Handling")
    print("3. Print Current Time")
    print("4. File Word Count")
    print("5. Exit")

    choice = input("\nEnter your choice (1-5): ")

    if choice == '1':
        print_name_times()
    elif choice == '2':
        handle_division()
    elif choice == '3':
        print_current_time()
    elif choice == '4':
        file_word_count()
    elif choice == '5':
        print("Goodbye!")
        break
    else:
        print("Invalid choice! Please try again.")
```

### 6. Expected Output

```text
==================================================
PYTHON PROGRAMS MENU
==================================================
1. Print Name 'n' Times
2. Division with Exception Handling
3. Print Current Time
4. File Word Count
5. Exit

Enter your choice (1-5): 1
=== Print Name 'n' Times ===
Enter name: Savitribai Phule Pune University
Enter n: 3
Using for loop:
Savitribai Phule Pune University
Savitribai Phule Pune University
Savitribai Phule Pune University
Using while loop:
Savitribai Phule Pune University
Savitribai Phule Pune University
Savitribai Phule Pune University

Enter your choice (1-5): 2
=== Division with Exception Handling ===
Enter numerator: 100
Enter denominator: 0
Error: Cannot divide by zero!

Enter your choice (1-5): 3
=== Current Time (10 times with 10s interval) ===
Time 1: 10:15:00
Time 2: 10:15:10
...
Time 10: 10:16:30

Enter your choice (1-5): 4
=== File Word Count ===
Enter filename: myfile.txt
Line 1: 5 words
Line 2: 4 words
Line 3: 4 words
Line 4: 6 words

Enter your choice (1-5): 5
Goodbye!
```

### 7. Result

The advanced Python program on Raspberry Pi was successfully executed and verified. For/while iteration loops, exception trapping (ZeroDivisionError and ValueError), periodic time telemetry scheduling, and line-by-line file word counting operated with complete stability and accuracy.
