
import numpy as np

arr1 = np.array([1, 2])
arr2 = np.array([3, 4])

# Stacking arrays vertically and horizontally
arr_vert = np.vstack((arr1, arr2))
arr_horiz = np.hstack((arr1, arr2))

print("Vertically Stacked Array:\n", arr_vert)
print("Horizontally Stacked Array:\n", arr_horiz)

# Splitting an array
arr_to_split = np.array([1, 2, 3, 4, 5, 6])

# Split into 3 parts
arr_split = np.split(arr_to_split, 3)
print("Split Arrays:", arr_split)
