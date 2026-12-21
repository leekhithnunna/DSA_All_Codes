# General representation of a graph
class Graph:
    def __init__(self):
        self.edges = {}

    def add_edge(self, u, v):
        if u not in self.edges:
            self.edges[u] = []
        self.edges[u].append(v)

    def display(self):
        for node, neighbors in self.edges.items():
            print(f"{node}: {', '.join(map(str, neighbors))}")

# Example Usage
graph = Graph()
n = int(input("Enter the number of edges: "))
print("Enter edges in the format 'u v':")
for _ in range(n):
    u, v = map(int, input().split())
    graph.add_edge(u, v)

print("Graph Representation:")
graph.display()
