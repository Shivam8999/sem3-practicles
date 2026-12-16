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
