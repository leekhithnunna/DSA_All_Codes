import numpy as np

# Random integer array
arr = np.random.randint(1, 10, size=(3, 3))
print("Random Integer Array:\n", arr)

# Random float array
arr_float = np.random.rand(2, 3)
print("Random Float Array:\n", arr_float)

# Random sample from normal distribution
arr_norm = np.random.randn(2, 2)
print("Random Normal Distribution Array:\n", arr_norm)
