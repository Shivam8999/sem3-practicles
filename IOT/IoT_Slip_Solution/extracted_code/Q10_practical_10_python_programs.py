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
