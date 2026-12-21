import numpy as np

arr = np.array([[1, 2], [3, 4]])
scalar = 2

# Broadcasting scalar to array
result = arr * scalar
print("Result after broadcasting:\n", result)
