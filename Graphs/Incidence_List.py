# Incidence List Representation
def incidence_list():
    n = int(input("Enter the number of vertices: "))
    m = int(input("Enter the number of edges: "))
    edges = []

    print("Enter edges in the format 'u v':")
    for _ in range(m):
        u, v = map(int, input().split())
        edges.append((u, v))

    print("Incidence List:")
    for i, (u, v) in enumerate(edges, start=1):
        print(f"Edge {i}: {u} -> {v}")

incidence_list()
