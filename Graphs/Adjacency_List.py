# Adjacency List Representation
def adjacency_list():
    n = int(input("Enter the number of vertices: "))
    m = int(input("Enter the number of edges: "))
    adj_list = {i: [] for i in range(1, n + 1)}

    print("Enter edges in the format 'u v':")
    for _ in range(m):
        u, v = map(int, input().split())
        adj_list[u].append(v)
        adj_list[v].append(u)  # For undirected graph

    print("Adjacency List:")
    for vertex, neighbors in adj_list.items():
        print(f"{vertex}: {', '.join(map(str, neighbors))}")

adjacency_list()
