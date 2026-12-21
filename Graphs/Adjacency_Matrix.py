# Adjacency Matrix Representation
def adjacency_matrix():
    n = int(input("Enter the number of vertices: "))
    m = int(input("Enter the number of edges: "))
    adj_matrix = [[0] * n for _ in range(n)]

    print("Enter edges in the format 'u v':")
    for _ in range(m):
        u, v = map(int, input().split())
        adj_matrix[u - 1][v - 1] = 1
        adj_matrix[v - 1][u - 1] = 1  # For undirected graph

    print("Adjacency Matrix:")
    for row in adj_matrix:
        print(" ".join(map(str, row)))

adjacency_matrix()
