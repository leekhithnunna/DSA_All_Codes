# Incidence Matrix Representation
def incidence_matrix():
    n = int(input("Enter the number of vertices: "))
    m = int(input("Enter the number of edges: "))
    inc_matrix = [[0] * m for _ in range(n)]

    print("Enter edges in the format 'u v':")
    for edge_id in range(m):
        u, v = map(int, input().split())
        inc_matrix[u - 1][edge_id] = 1
        inc_matrix[v - 1][edge_id] = 1  # For undirected graph

    print("Incidence Matrix:")
    for row in inc_matrix:
        print(" ".join(map(str, row)))

incidence_matrix()
