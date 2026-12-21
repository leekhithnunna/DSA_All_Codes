# Basic Sparse Matrix Representation
def sparse_matrix():
    rows = int(input("Enter the number of rows: "))
    cols = int(input("Enter the number of columns: "))
    num_entries = int(input("Enter the number of non-zero entries: "))

    sparse_matrix = {}

    print("Enter entries in the format 'row col value':")
    for _ in range(num_entries):
        r, c, v = map(int, input().split())
        sparse_matrix[(r, c)] = v

    print("\nSparse Matrix Representation:")
    print(f"Rows: {rows}, Columns: {cols}")
    print("Non-zero elements:")
    for (r, c), v in sorted(sparse_matrix.items()):
        print(f"({r}, {c}) -> {v}")

# Run the Sparse Matrix function
sparse_matrix()
