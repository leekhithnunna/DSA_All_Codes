import tkinter as tk
from tkinter import messagebox

class GraphGUI:
    def __init__(self, root):
        self.root = root
        self.root.title("Adjacency List Representation")

        # Initialize data structures
        self.vertices = 0
        self.edges = 0
        self.edge_entries = []

        # Input for number of vertices
        self.vertex_label = tk.Label(root, text="Number of Vertices:")
        self.vertex_label.pack()
        self.vertex_entry = tk.Entry(root)
        self.vertex_entry.pack()

        # Input for number of edges
        self.edge_label = tk.Label(root, text="Number of Edges:")
        self.edge_label.pack()
        self.edge_entry = tk.Entry(root)
        self.edge_entry.pack()

        # Submit button to initialize graph structure
        self.submit_button = tk.Button(root, text="Submit", command=self.init_graph)
        self.submit_button.pack()

        # Frame to hold edge input fields dynamically
        self.edge_frame = tk.Frame(root)
        self.edge_frame.pack()

        # Display adjacency list button
        self.display_button = tk.Button(root, text="Display Adjacency List", command=self.display_adjacency_list)
        self.display_button.pack()
        self.adj_list_label = tk.Label(root, text="Adjacency List:")
        self.adj_list_label.pack()
        self.result_label = tk.Label(root, text="", justify="left")
        self.result_label.pack()

    def init_graph(self):
        try:
            self.vertices = int(self.vertex_entry.get())
            self.edges = int(self.edge_entry.get())
            if self.vertices <= 0 or self.edges < 0:
                raise ValueError("Number of vertices must be > 0 and edges >= 0.")
            self.edge_entries.clear()
            for widget in self.edge_frame.winfo_children():
                widget.destroy()
            tk.Label(self.edge_frame, text="Enter edges (u v):").pack()
            for i in range(self.edges):
                edge_entry = tk.Entry(self.edge_frame)
                edge_entry.pack()
                self.edge_entries.append(edge_entry)
        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid input: {e}")

    def display_adjacency_list(self):
        try:
            adj_list = {i: [] for i in range(1, self.vertices + 1)}
            for edge_entry in self.edge_entries:
                u, v = map(int, edge_entry.get().split())
                adj_list[u].append(v)
                adj_list[v].append(u)  # For undirected graph

            result = "\n".join(f"{vertex}: {', '.join(map(str, neighbors))}" for vertex, neighbors in adj_list.items())
            self.result_label.config(text=result)
        except ValueError:
            messagebox.showerror("Input Error", "Invalid edge format. Please enter edges as 'u v'.")

# Run the application
if __name__ == "__main__":
    root = tk.Tk()
    app = GraphGUI(root)
    root.mainloop()
