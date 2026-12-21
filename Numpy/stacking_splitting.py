import numpy as np

arr1 = np.array([1, 2])
arr2 = np.array([3, 4])

# Stacking arrays vertically and horizontally
vertically_stacked = np.vstack((arr1, arr2))
horizontally_stacked = np.hstack((arr1, arr2))

print("Vertically Stacked Array:\n", vertically_stacked)
print("Horizontally Stacked Array:\n", horizontally_stacked)

# Splitting an array
arr_to_split = np.array([1, 2, 3, 4, 5, 6])

# Split into 3 parts
split_arr = np.split(arr_to_split, 3)
print("Split Arrays:", split_arr)
