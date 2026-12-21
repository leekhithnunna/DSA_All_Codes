import tkinter as tk
from tkinter import messagebox


class IncidenceMatrixGUI:
    def __init__(self, root):
        self.root = root
        self.root.title("Incidence Matrix Representation")

        # Initialize variables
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

        # Submit button to initialize edge input
        self.submit_button = tk.Button(root, text="Submit", command=self.init_edges)
        self.submit_button.pack()

        # Frame to hold edge input fields dynamically
        self.edge_frame = tk.Frame(root)
        self.edge_frame.pack()

        # Display incidence matrix button
        self.display_button = tk.Button(root, text="Display Incidence Matrix", command=self.display_incidence_matrix)
        self.display_button.pack()
        self.result_label = tk.Label(root, text="Incidence Matrix:", justify="left")
        self.result_label.pack()
        self.result_output = tk.Label(root, text="", justify="left")
        self.result_output.pack()

    def init_edges(self):
        try:
            self.vertices = int(self.vertex_entry.get())
            self.edges = int(self.edge_entry.get())
            if self.vertices <= 0 or self.edges < 0:
                raise ValueError("Number of vertices must be > 0 and edges >= 0.")

            self.edge_entries.clear()
            for widget in self.edge_frame.winfo_children():
                widget.destroy()
            tk.Label(self.edge_frame, text="Enter edges (u v):").pack()
            for _ in range(self.edges):
                edge_entry = tk.Entry(self.edge_frame)
                edge_entry.pack()
                self.edge_entries.append(edge_entry)
        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid input: {e}")

    def display_incidence_matrix(self):
        try:
            # Create incidence matrix initialized to 0
            inc_matrix = [[0] * self.edges for _ in range(self.vertices)]

            # Fill the incidence matrix with 1s for each edge
            for edge_id, edge_entry in enumerate(self.edge_entries):
                u, v = map(int, edge_entry.get().split())
                if not (1 <= u <= self.vertices and 1 <= v <= self.vertices):
                    raise ValueError(f"Vertices must be between 1 and {self.vertices}.")
                inc_matrix[u - 1][edge_id] = 1
                inc_matrix[v - 1][edge_id] = 1  # For undirected graph

            result = "\n".join(" ".join(map(str, row)) for row in inc_matrix)
            self.result_output.config(text=result)
        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid edge format or range: {e}")
        except IndexError:
            messagebox.showerror("Input Error", "Please ensure all edges are correctly entered.")


# Run the application
if __name__ == "__main__":
    root = tk.Tk()
    app = IncidenceMatrixGUI(root)
    root.mainloop()
