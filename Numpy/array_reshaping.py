import numpy as np

arr = np.array([1, 2, 3, 4, 5, 6, 7, 8, 9])

# Reshape 1D to 2D (3x3 matrix)
reshaped_arr = arr.reshape(3, 3)
print("Reshaped Array (3x3):\n", reshaped_arr)

# Reshape 2D to 1D
flattened_arr = reshaped_arr.flatten()
print("Flattened Array:", flattened_arr)
