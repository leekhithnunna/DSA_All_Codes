import tkinter as tk
from tkinter import messagebox
import matplotlib.pyplot as plt
import networkx as nx
from matplotlib.backends.backend_tkagg import FigureCanvasTkAgg


class SparseMatrixGUI:
    def __init__(self, root):
        self.root = root
        self.root.title("Sparse Matrix Representation")

        # Initialize variables
        self.rows = 0
        self.cols = 0
        self.num_entries = 0
        self.entry_fields = []

        # Input for number of rows
        self.row_label = tk.Label(root, text="Number of Rows:")
        self.row_label.pack()
        self.row_entry = tk.Entry(root)
        self.row_entry.pack()

        # Input for number of columns
        self.col_label = tk.Label(root, text="Number of Columns:")
        self.col_label.pack()
        self.col_entry = tk.Entry(root)
        self.col_entry.pack()

        # Input for number of non-zero entries
        self.num_entries_label = tk.Label(root, text="Number of Non-zero Entries:")
        self.num_entries_label.pack()
        self.num_entries_entry = tk.Entry(root)
        self.num_entries_entry.pack()

        # Submit button to initialize entry fields
        self.submit_button = tk.Button(root, text="Submit", command=self.init_entries)
        self.submit_button.pack()

        # Frame to hold entry fields dynamically for non-zero entries
        self.entry_frame = tk.Frame(root)
        self.entry_frame.pack()

        # Display sparse matrix button
        self.display_button = tk.Button(root, text="Display Sparse Matrix", command=self.display_sparse_matrix)
        self.display_button.pack()

        # Draw graph button
        self.draw_button = tk.Button(root, text="Draw Graph", command=self.draw_graph)
        self.draw_button.pack()

        # Result Labels
        self.result_label = tk.Label(root, text="Sparse Matrix Representation:", justify="left")
        self.result_label.pack()
        self.result_output = tk.Label(root, text="", justify="left")
        self.result_output.pack()

        # Create a canvas to display the graph
        self.canvas_frame = tk.Frame(root)
        self.canvas_frame.pack()

    def init_entries(self):
        try:
            self.rows = int(self.row_entry.get())
            self.cols = int(self.col_entry.get())
            self.num_entries = int(self.num_entries_entry.get())

            if self.rows <= 0 or self.cols <= 0 or self.num_entries < 0:
                raise ValueError("Rows, columns must be > 0, and non-zero entries must be >= 0.")

            # Clear previous entry fields
            for widget in self.entry_frame.winfo_children():
                widget.destroy()

            self.entry_fields.clear()
            tk.Label(self.entry_frame, text="Enter non-zero entries (row col value):").pack()

            for _ in range(self.num_entries):
                entry = tk.Entry(self.entry_frame)
                entry.pack()
                self.entry_fields.append(entry)

        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid input: {e}")

    def display_sparse_matrix(self):
        try:
            sparse_matrix = {}

            # Read the non-zero entries from the fields
            for entry_field in self.entry_fields:
                r, c, v = map(int, entry_field.get().split())
                if not (1 <= r <= self.rows and 1 <= c <= self.cols):
                    raise ValueError(f"Row must be between 1 and {self.rows}, column must be between 1 and {self.cols}.")
                sparse_matrix[(r, c)] = v

            # Prepare the result string to display
            result = f"Rows: {self.rows}, Columns: {self.cols}\nNon-zero elements:"
            result += "\n" + "\n".join(f"({r}, {c}) -> {v}" for (r, c), v in sorted(sparse_matrix.items()))

            # Display the result
            self.result_output.config(text=result)

        except ValueError as e:
            messagebox.showerror("Input Error", f"Invalid entry format or out of range: {e}")

    def draw_graph(self):
        try:
            # Read the sparse matrix entries and create a graph
            sparse_matrix = {}

            for entry_field in self.entry_fields:
                r, c, v = map(int, entry_field.get().split())
                if not (1 <= r <= self.rows and 1 <= c <= self.cols):
                    raise ValueError(f"Row must be between 1 and {self.rows}, column must be between 1 and {self.cols}.")
                sparse_matrix[(r, c)] = v

            # Create a graph using networkx
            G = nx.Graph()
            for (r, c), v in sparse_matrix.items():
                G.add_edge(r, c, weight=v)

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
            messagebox.showerror("Input Error", f"Invalid entry format or out of range: {e}")


# Run the application
if __name__ == "__main__":
    root = tk.Tk()
    app = SparseMatrixGUI(root)
    root.mainloop()
