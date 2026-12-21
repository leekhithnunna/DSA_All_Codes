
import numpy as np

arr = np.array([10, 20, 30, 40, 50])

# Indexing
print("Element at index 2:", arr[2])

# Slicing
print("Elements from index 1 to 3:", arr[1:4])

# 2D array slicing
arr_2d = np.array([[1, 2, 3], [4, 5, 6], [7, 8, 9]])
print("Sub-array (1:2, 1:3):\n", arr_2d[1:2, 1:3])
