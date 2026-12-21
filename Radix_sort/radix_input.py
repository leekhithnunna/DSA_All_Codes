def get_digit(number, place):
    """
    Get the digit at a specific place value.
    For example, place = 1 means units, place = 10 means tens, etc.
    """
    return (number // place) % 10

def counting_sort(arr, place):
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

def radix_sort(arr):
    """
    Perform Radix Sort by sorting based on each digit starting from the least significant digit.
    """
    # Find the maximum number to determine the number of digits
    max_num = max(arr)
    place = 1  # Start with the units place

    # Perform counting sort for every digit
    while max_num // place > 0:
        print(f"Sorting by place {place}: {arr}")
        counting_sort(arr, place)
        place *= 10  # Move to the next place (tens, hundreds, etc.)
    print(f"Sorted Array: {arr}")

# Input from user
arr = list(map(int, input("Enter the numbers to be sorted, separated by spaces: ").split()))

print("Original Array:", arr)
radix_sort(arr)
