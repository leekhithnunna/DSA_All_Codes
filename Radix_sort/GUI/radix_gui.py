import tkinter as tk
from tkinter import messagebox

def get_digit(number, place):
    """
    Get the digit at a specific place value.
    For example, place = 1 means units, place = 10 means tens, etc.
    """
    return (number // place) % 10

def counting_sort(arr, place, steps):
    """
    Perform counting sort based on the digit at 'place' value.
    This will sort the array based on the current place (units, tens, hundreds, etc.)
    """
    output = [0] * len(arr)  # Output array to store sorted numbers
    count = [0] * 10         # Count array for digits 0-9

    # Store the count of occurrences in count[]
    for num in arr:
        digit = get_digit(num, place)
        count[digit] += 1

    # Change count[i] so that it now contains actual position of the digit
    for i in range(1, 10):
        count[i] += count[i - 1]

    # Build the output array
    for i in range(len(arr) - 1, -1, -1):
        num = arr[i]
        digit = get_digit(num, place)
        output[count[digit] - 1] = num
        count[digit] -= 1

    # Copy the sorted numbers into the original array
    for i in range(len(arr)):
        arr[i] = output[i]

    steps.append(list(arr))  # Append the array after each step for display

def radix_sort(arr, steps):
    """
    Perform Radix Sort by sorting based on each digit starting from the least significant digit.
    """
    # Find the maximum number to determine the number of digits
    max_num = max(arr)
    place = 1  # Start with the units place

    # Perform counting sort for every digit
    while max_num // place > 0:
        counting_sort(arr, place, steps)
        place *= 10  # Move to the next place (tens, hundreds, etc.)

def on_sort():
    try:
        # Get the input from the user
        arr = list(map(int, entry.get().split()))
        steps = [list(arr)]  # Initialize steps with the original array
        
        # Clear the output box
        output_box.delete(1.0, tk.END)
        output_box.insert(tk.END, "Sorting process:\n")
        
        # Run radix sort
        radix_sort(arr, steps)

        # Display the sorting steps
        for step in steps:
            output_box.insert(tk.END, f"{step}\n")
        
        # Display the sorted array
        output_box.insert(tk.END, f"\nSorted Array: {arr}\n")

    except ValueError:
        messagebox.showerror("Invalid Input", "Please enter a list of integers separated by spaces.")

# Create the main window
root = tk.Tk()
root.title("Radix Sort with Step-by-Step Visualization")

# Input label and entry box
input_label = tk.Label(root, text="Enter numbers to sort (separate by spaces):")
input_label.pack(pady=10)

entry = tk.Entry(root, width=50)
entry.pack(pady=10)

# Sort button
sort_button = tk.Button(root, text="Sort", command=on_sort)
sort_button.pack(pady=20)

# Output box to display the sorting steps and the final result
output_box = tk.Text(root, width=50, height=15)
output_box.pack(pady=10)

# Run the GUI loop
root.mainloop()
