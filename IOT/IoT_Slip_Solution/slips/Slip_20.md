# Slip 20 — IoT Practical Solution (Practical 9: Python Programs on Raspberry Pi (Interactive Menu))

## Question

**Slip 20 (`CS-604-MJP` — Page 20, Q.2):**
> Q.2 Write python programs on Pi like:
> a) Read your name and print Hello message with name
> b) Read two numbers and print their sum, difference, product and division.
> c) Word and character count of a given string.
> d) Area of a given shape (rectangle, triangle and circle) reading shape and appropriate values from standard input. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 9):**
> Q9. Write, execute, and analyze an interactive menu-driven Python program on Raspberry Pi to perform:
> a) Read name and print Hello greeting message with name
> b) Read two numbers and print their sum, difference, product, and division
> c) Compute word and character count (with and without whitespace) of a given string
> d) Compute area of geometric shapes (rectangle, triangle, circle) reading dimensional parameters from standard input.

---

## Answer

### 1. Aim
To write, execute, and analyze an interactive menu-driven Python program on Raspberry Pi to perform greeting output, arithmetic calculations, string word/character counting, and geometric shape area calculation from standard input.

### 2. Software Requirements
- Hardware Platform: Raspberry Pi 4 Model B (Quad-core Cortex-A72).
- Operating System: Raspberry Pi OS (Debian Linux).
- Python Interpreter: Python 3.x (CPython runtime).
- Standard Library: `math` (for geometric calculations).

### 3. Hardware / Component / Architecture Specification

| Module Function | Standard Input Parameters | Algorithmic Operation | Formatted Output |
|---|---|---|---|
| `hello_name()` | User name string | Formats greeting using f-string interpolation | `Hello <name>! Nice to meet you.` |
| `calculator()` | `num1, num2` (floats) | Computes sum, difference, product; checks `num2 != 0` for division | Sum, Diff, Product, Division (`.2f`) |
| `word_character_count()` | Input text string | `len(text)`, `len(text.replace(' ', ''))`, `len(text.split())` | Total chars, chars w/o spaces, words |
| `area_calculator()` | Shape choice (`1/2/3`) + dims | Rect: `l*w` | Tri: `0.5*b*h` | Circle: `pi*r^2` | Calculated area formatted to 2 decimals |
| Main Menu Loop | Menu choice (`1-5`) | Infinite `while True` loop with branching control | Dynamic submenu invocation or exit |

### 4. Procedure / Steps
1. Open terminal on Raspberry Pi and navigate to the working folder.
2. Launch the application: `python3 practical_9_python_menu.py`.
3. Select Option 1 (Hello Name): Enter user name; verify personalized greeting output.
4. Select Option 2 (Calculator): Enter two numbers; verify addition, subtraction, multiplication, and safe division (preventing zero division crash).
5. Select Option 3 (Word & Character Counter): Input sentence string; verify characters with spaces, characters without spaces, and word count.
6. Select Option 4 (Area Calculator): Choose shape (Rectangle, Triangle, Circle) and input dimensions; verify area calculations.
7. Select Option 5: Exit cleanly.

### 5. Program Code (`practical_9_python_menu.py`)

```python
# Slip 9 :-
# Write python programs on Pi :
# a) Read your name and print Hello message with name
# b) Read two numbers and print their sum, difference, product and division.
# c) Word and character count of a given string.
# d) Area of a given shape (rectangle, triangle and circle) reading shape and appropriate values from standard input.

# Combined program with menu
import math

def hello_name():
    name = input("\nEnter your name: ")
    print(f"Hello {name}! Nice to meet you.")

def calculator():
    num1 = float(input("\nEnter first number: "))
    num2 = float(input("Enter second number: "))

    print(f"\nSum: {num1} + {num2} = {num1 + num2}")
    print(f"Difference: {num1} - {num2} = {num1 - num2}")
    print(f"Product: {num1} * {num2} = {num1 * num2}")

    if num2 != 0:
        print(f"Division: {num1} / {num2} = {num1 / num2:.2f}")
    else:
        print("Division: Cannot divide by zero!")

def word_character_count():
    text = input("\nEnter a string: ")
    print(f"\nOriginal string: '{text}'")
    print(f"Character count (with spaces): {len(text)}")
    print(f"Character count (without spaces): {len(text.replace(' ', ''))}")
    print(f"Word count: {len(text.split())}")

def area_calculator():
    print("\n1. Rectangle\n2. Triangle\n3. Circle")
    choice = input("Choose shape (1/2/3): ")

    if choice == '1':
        l = float(input("Enter length: "))
        w = float(input("Enter width: "))
        print(f"Area of rectangle: {l * w:.2f}")

    elif choice == '2':
        b = float(input("Enter base: "))
        h = float(input("Enter height: "))
        print(f"Area of triangle: {0.5 * b * h:.2f}")

    elif choice == '3':
        r = float(input("Enter radius: "))
        print(f"Area of circle: {math.pi * r ** 2:.2f}")

    else:
        print("Invalid choice!")

# Main menu
while True:
    print("\n" + "="*40)
    print("PYTHON PROGRAMS MENU")
    print("="*40)
    print("1. Hello Name")
    print("2. Calculator")
    print("3. Word & Character Counter")
    print("4. Area Calculator")
    print("5. Exit")

    choice = input("\nEnter your choice (1-5): ")

    if choice == '1':
        hello_name()
    elif choice == '2':
        calculator()
    elif choice == '3':
        word_character_count()
    elif choice == '4':
        area_calculator()
    elif choice == '5':
        print("Goodbye!")
        break
    else:
        print("Invalid choice! Please try again.")
```

### 6. Expected Output

```text
========================================
PYTHON PROGRAMS MENU
========================================
1. Hello Name
2. Calculator
3. Word & Character Counter
4. Area Calculator
5. Exit

Enter your choice (1-5): 1
Enter your name: Anush
Hello Anush! Nice to meet you.

Enter your choice (1-5): 2
Enter first number: 25.5
Enter second number: 5.0
Sum: 25.5 + 5.0 = 30.5
Difference: 25.5 - 5.0 = 20.5
Product: 25.5 * 5.0 = 127.5
Division: 25.5 / 5.0 = 5.10

Enter your choice (1-5): 3
Enter a string: Internet of Things Practical Examination
Original string: 'Internet of Things Practical Examination'
Character count (with spaces): 40
Character count (without spaces): 36
Word count: 5

Enter your choice (1-5): 4
1. Rectangle
2. Triangle
3. Circle
Choose shape (1/2/3): 3
Enter radius: 7
Area of circle: 153.94

Enter your choice (1-5): 5
Goodbye!
```

### 7. Result

The menu-driven Python application was successfully executed on Raspberry Pi. All mathematical operations, string tokenization routines, geometric area formulas, and CLI control flows functioned with high precision and robust input validation.
