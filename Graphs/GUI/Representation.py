import tkinter as tk
from tkinter import messagebox
import matplotlib.pyplot as plt
import networkx as nx
from matplotlib.backends.backend_tkagg import FigureCanvasTkAgg


class Graph:
    def __init__(self):
        self.edges = {}

    def add_edge(self, u, v):
        if u not in self.edges:
            self.edges[u] = []
        self.edges[u].append(v)

    def display(self):
        graph_str = ""
        for node, neighbors in self.edges.items():
            graph_str += f"{node}: {', '.join(map(str, neighbors))}\n"
        return graph_str


class GraphGUI:
    def __init__(self, root):
        self.root = root
        self.root.title("Graph Representation")

        self.graph = Graph()
        self.entry_fields = []

        # Input for number of edges
        self.num_edges_label = tk.Label(root, text="Number of Edges:")
        self.num_edges_label.pack()
        self.num_edges_entry = tk.Entry(root)
        self.num_edges_entry.pack()

        # Submit button to initialize edge fields
        self.submit_button = tk.Button(root, text="Submit", command=self.init_edge_entries)
        self.submit_button.pack()

        # Frame to hold entry fields dynamically for edges
        self.entry_frame = tk.Frame(root)
        self.entry_frame.pack()

        # Display graph button
        self.display_button = tk.Button(root, text="Display Graph", command=self.display_graph)
        self.display_button.pack()

        # Draw graph button
        self.draw_button = tk.Button(root, text="Draw Graph", command=self.draw_graph)
        self.draw_button.pack()

        # Result Labels
        self.result_label = tk.Label(root, text="Graph Representation:", justify="left")
        self.result_label.pack()
        self.result_output = tk.Label(root, text="", justify="left")
        self.result_output.pack()

        # Create a canvas to display the graph
        self.canvas_frame = tk.Frame(root)
        self.canvas_frame.pack()

    def init_edge_entries(self):
        try:
            num_edges = int(self.num_edges_entry.get())
            if num_edges <= 0:
                raise ValueError("Number of edges must be greater than 0.")

            # Clear previous entry fields
            for widget in self.entry_frame.winfo_children():
                widget.destroy()

            self.entry_fields.clear()
            tk.Label(self.entry_frame, text="Enter edges (u v):").pack()

            for _ in range(num_edges):
                entry = tk.Entry(self.entry_frame)
                entry.pack()
                self.entry_fields.append(entry)

        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid input: {e}")

    def display_graph(self):
        try:
            # Clear the graph before displaying new data
            self.graph = Graph()

            # Read the edges from the fields
            for entry_field in self.entry_fields:
                u, v = map(int, entry_field.get().split())
                self.graph.add_edge(u, v)

            # Display the graph as a string
            graph_str = self.graph.display()
            self.result_output.config(text=graph_str)

        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid entry format: {e}")

    def draw_graph(self):
        try:
            # Create a networkx graph
            G = nx.Graph()

            # Add edges from the graph object
            for u, neighbors in self.graph.edges.items():
                for v in neighbors:
                    G.add_edge(u, v)

            # Clear previous graph on canvas
            for widget in self.canvas_frame.winfo_children():
                widget.destroy()

            # Create a figure for plotting
            fig, ax = plt.subplots(figsize=(8, 6))
            pos = nx.spring_layout(G)  # Positioning of nodes
            nx.draw(G, pos, with_labels=True, node_size=2000, node_color="lightblue", font_size=12, font_weight="bold", ax=ax)
            labels = nx.get_edge_attributes(G, 'weight')
            nx.draw_networkx_edge_labels(G, pos, edge_labels=labels, ax=ax)

            # Display the figure on the Tkinter canvas
            canvas = FigureCanvasTkAgg(fig, master=self.canvas_frame)
            canvas.draw()
            canvas.get_tk_widget().pack()

        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid entry format: {e}")


# Run the application
if __name__ == "__main__":
    root = tk.Tk()
    app = GraphGUI(root)
    root.mainloop()
