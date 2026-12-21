<div align="center">

<img src="https://raw.githubusercontent.com/leekhithnunna/DSA_All_Codes/main/.github/assets/banner.png" alt="DSA All Codes Banner" width="100%"/>

# 🧠 DSA All Codes

### *One Repository. Three Languages. Every Data Structure & Algorithm You Need.*

**A comprehensive, polyglot collection of Data Structures and Algorithms implementations in Java, Python, and Scala — from array fundamentals to self-balancing AVL trees, from hashing schemes to functional programming patterns.**

<br>

[![Build](https://img.shields.io/badge/build-passing-brightgreen?style=for-the-badge)](https://github.com/leekhithnunna/DSA_All_Codes/actions)
[![Languages](https://img.shields.io/badge/languages-3-blueviolet?style=for-the-badge)](#-tech-stack-matrix)
[![Code Size](https://img.shields.io/github/languages/code-size/leekhithnunna/DSA_All_Codes?style=for-the-badge&color=informational)](https://github.com/leekhithnunna/DSA_All_Codes)
[![Version](https://img.shields.io/badge/version-1.0.0-blue?style=for-the-badge)](#-roadmap)
[![License: MIT](https://img.shields.io/badge/license-MIT-yellow?style=for-the-badge)](./LICENSE)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-ff69b4?style=for-the-badge)](#-contributing)

<br>

**[Features](#-features)** • **[Architecture](#-architecture)** • **[Installation](#-installation)** • **[Usage](#-usage)** • **[Roadmap](#-roadmap)** • **[Contributing](#-contributing)**

</div>

---

## 📖 Overview

`DSA_All_Codes` is a curated, topic-organized reference repository built while learning Data Structures and Algorithms at **Amrita Vishwa Vidyapeetham**. Every core DSA topic is implemented from scratch — **no libraries doing the heavy lifting** — across **Java**, **Python**, and **Scala**, including interactive GUI visualizers for arrays, graphs, stacks, queues, recursion, and radix sort.

<br>

<div align="center">

| 📊 Repo Stats | 💡 Value |
|:---:|:---|
| **136** source files | Interview-ready, from-scratch implementations |
| **15** topic modules | Console **and** GUI variants included |
| **3** languages | Compare the same concept across paradigms |

</div>

---

## ✨ Features

<details open>
<summary><b>Click to expand the full feature matrix</b></summary>

<br>

| 🧩 Feature | 📝 Description | 🛠 Language |
|:---|:---|:---:|
| **🔢 Arrays & Sorting** | Insert / delete / search / traverse operations plus **Bubble, Insertion, Selection & Merge Sort**, Linear & Binary Search — with a Swing GUI visualizer | Java |
| **🔗 Linked Lists** | Full coverage of **Singly, Doubly, Circular Singly & Circular Doubly** lists — insert, delete, search, bidirectional traversal | Java |
| **🧱 Stacks & Queues** | Array-based, linked-list-based (singly/doubly/circular/circular-doubly) implementations **with GUIs** | Java |
| **🌍 Real-World Applications** | Balanced parentheses, infix→postfix, expression parsing, text-editor undo, BFS, print spooling, round-robin scheduling, bounded buffers, call centers | Java |
| **🌳 Trees** | Binary Trees (array & linked), **Binary Search Trees**, **self-balancing AVL Trees**, and full Inorder / Preorder / Postorder traversals | Java |
| **#️⃣ Hashing Techniques** | Direct addressing, linear & quadratic probing, double hashing, separate chaining, **cuckoo** and **hopscotch** hashing | Python |
| **📊 Graph Representations** | Adjacency List / Matrix, Incidence List / Matrix, Sparse Matrix — each with GUI visualizations | Python |
| **⚡ Radix Sort** | Core LSD radix sort, input-driven variant, and an animated GUI | Python |
| **🔄 Recursion** | Classics (factorial, Fibonacci, GCD, power) and advanced (permutations, palindromes, Towers of Hanoi, recursive binary search) — menu-driven console + GUI | Java |
| **🧮 NumPy Mastery** | Creation, indexing, slicing, reshaping, stacking/splitting, aggregation, broadcasting, linear algebra, ufuncs | Python |
| **λ Scala Functional DSA** | Immutable collections (List/Set/Map), cons-cell linked lists, MapReduce, OOP (classes, overloading, polymorphism), and a Library Management System | Scala |

</details>

---

## 🏗 Architecture

```mermaid
flowchart TB
    subgraph ROOT["DSA_All_Codes"]
        direction TB
        A[" Arrays<br/>(Java) "]
        B[" Linked_Lists<br/>(Java) "]
        C[" Stacks & Queues<br/>(Java) "]
        D[" Trees<br/>(Java) "]
        E[" Recursion<br/>(Java) "]
        F[" Hashing<br/>(Python) "]
        G[" Graphs<br/>(Python) "]
        H[" Radix_sort & NumPy<br/>(Python) "]
        I[" Scala Modules<br/>(Functional + OOP) "]
    end

    CORE(("🧠 Data Structures<br/>& Algorithms"))

    CORE --> A & B & C & D & E & F & G & H & I

    A --> GUI1["🖥 Array GUI"]
    C --> GUI2["🖥 Stack / Queue / Recursion GUIs"]
    G --> GUI3["🖥 Graph Representation GUIs"]
    H --> GUI4["🖥 Radix Sort GUI"]
```

<details>
<summary>📸 <b>Demo Screenshots & GIFs</b> — <i>placeholders, drop your captures here</i></summary>

<br>

| Array Operations GUI | Graph Representation GUI | Radix Sort GUI |
|:---:|:---:|:---:|
| `![Array GUI](docs/demo-array-gui.gif)` | `![Graph GUI](docs/demo-graph-gui.gif)` | `![Radix GUI](docs/demo-radix-gui.gif)` |

> 📌 Add your recordings under a `docs/` folder and replace the placeholders above.

</details>

---

## 🧰 Tech Stack Matrix

<table>
<tr>
<td align="center" width="25%"><b>☕ Core Logic</b><br><br>
<img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white"/>
<img src="https://img.shields.io/badge/Scala-DC322F?style=for-the-badge&logo=scala&logoColor=white"/>
</td>
<td align="center" width="25%"><b>🖥 GUI Toolkits</b><br><br>
<img src="https://img.shields.io/badge/Swing-0078D7?style=for-the-badge&logo=java&logoColor=white"/>
<img src="https://img.shields.io/badge/Tkinter-FFD43B?style=for-the-badge&logo=python&logoColor=black"/>
</td>
<td align="center" width="25%"><b>🧮 Compute</b><br><br>
<img src="https://img.shields.io/badge/NumPy-01324B?style=for-the-badge&logo=numpy&logoColor=white"/>
<img src="https://img.shields.io/badge/scala--cli-DC322F?style=for-the-badge&logo=scala&logoColor=white"/>
</td>
<td align="center" width="25%"><b>🔧 Tooling</b><br><br>
<img src="https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white"/>
<img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white"/>
<img src="https://img.shields.io/badge/Metals-4B8BBE?style=for-the-badge"/>
</td>
</tr>
</table>

---

## 🗂 Project Directory Tree

```text
DSA_All_Codes/
├── Arrays/                          # 🎯 Array ops + Bubble/Insertion/Selection/Merge sort
│   ├── ArrayOperations.java             #   + Linear/Binary search
│   ├── ArrayOperationsGUI.java           # 🖥 Swing visualizer
│   └── ...
├── Basics_snippets/                # ⚡ Quick-reference core snippets
├── Graphs/                          # 🌍 Representations: adjacency & incidence (list/matrix)
│   ├── GUI/                              # 🖥 Tkinter visualizations
│   └── Sparse_matrix.py
├── Hashing/                         # #️⃣ All major collision-resolution schemes
│   ├── separate_chaining.py
│   ├── cuckoo_hashing.py
│   └── ...
├── Linked_Lists/                    # 🔗 Singly / doubly / circular / circular-doubly
├── Numpy/                           # 🧮 Full NumPy fundamentals course-in-code
├── Queue_Array/                     # 🚶 Array queue + GUI
├── Queue_LL/                        # 🚶 Linked-list queues (4 variants)
├── Radix_sort/                      # ⚡ LSD radix sort + GUI
├── Recurssion/                      # 🔄 Classic & advanced recursion + GUI
│   └── Advanced_Recursion/
├── Scala/                           # λ Functional & OO Scala programs
│   ├── ConsList.scala                    #   cons-cell functional linked list
│   ├── LibraryManagementSystem.scala
│   └── ...
├── Stack_and_Queue_Applications/    # 🌍 Real-world use cases (stack & queue)
├── Stack_Array/                     # 🧱 Array stack + GUI
├── Stack_LL/                        # 🧱 Linked-list stacks (4 variants)
├── Trees/                           # 🌳 Binary, BST, AVL + all traversals
├── .gitignore                       # 🧹 Excludes build artifacts & caches
├── LICENSE                          # ⚖ MIT License
└── README.md                        # 📘 You are here
```

---

## 🚀 Installation

### 📋 Prerequisites

| Tool | Minimum Version | Purpose |
|:---|:---:|:---|
| JDK | 8+ | Run Java modules (`javac` / `java`) |
| Python | 3.8+ | Run Python modules (hashing, graphs, NumPy, radix) |
| NumPy | 1.21+ | `pip install numpy` for the `Numpy/` module |
| scala-cli / sbt | Scala 3.x | Run the `Scala/` module |
| Tkinter | bundled | Python GUI visualizers |

### ⚙️ Setup

```bash
# 1. Clone the repository
git clone https://github.com/leekhithnunna/DSA_All_Codes.git
cd DSA_All_Codes

# 2. (Python modules) create an isolated environment
python -m venv .venv
source .venv/bin/activate        # Windows: .venv\Scripts\activate
pip install numpy
```

### 🔐 Environment Variables

> Not required — every module runs offline with zero configuration. The table documents the only optional tweak.

| Variable | Required | Default | Description |
|:---|:---:|:---|:---|
| `JAVA_HOME` | Optional ✔ | system JDK path | Resolves the `javac` / `java` toolchain |
| `PYTHONPATH` | Optional ✔ | repo root | Handy if you import helpers across Python modules |

---

## 🎮 Usage

### ☕ Java Modules

```bash
# Compile any module — e.g. merge sort
javac Arrays/MergeSort.java

# Run its main class
java Arrays.MergeSort        # package-less files: run from inside Arrays/

# GUI variants — e.g. the array visualizer
javac Arrays/ArrayOperationsGUI.java && java ArrayOperationsGUI
```

### 🐍 Python Modules

```bash
# Hashing — e.g. open addressing with linear probing
python Hashing/linear_probing.py

# Graph representation — e.g. adjacency list
python Graphs/Adjacency_List.py

# Radix sort with the GUI visualizer
python Radix_sort/GUI/radix_gui.py

# NumPy fundamentals
python Numpy/array_indexing_slicing.py
```

### λ Scala Modules

```bash
# Run any Scala source directly
scala-cli run Scala/ConsList.scala
scala-cli run Scala/LibraryManagementSystem.scala
```

<details>
<summary>📄 <b>Sample Output — Hashing (Separate Chaining)</b></summary>

```text
Hash Table (size = 7)
Index 0 : 70 -> 49 -> 56
Index 1 :
Index 2 : 23 -> 37
Index 3 : 10 -> 31
Index 4 :
Index 5 : 19
Index 6 : 33
Search 23 : FOUND at index 2
Delete 37 : removed; table re-printed
```

</details>

<details>
<summary>📄 <b>Sample Output — AVL Tree Rotations</b></summary>

```text
Insert sequence: 10, 20, 30
→ Imbalance at 10 (LL case) → Right Rotation at 10
In-order  : 10 20 30
Pre-order : 20 10 30
Height    : 1 (balanced)
```

</details>

<details>
<summary>⚙️ <b>Advanced Configuration — extending the repo</b></summary>

```text
DSA_All_Codes/
└── <YourTopic>/                 # 1. add a new topic folder (PascalCase)
    ├── <Algorithm>.java         # 2. one self-contained file per concept
    └── GUI/<Algorithm>GUI.java  # 3. optional visualizer subfolder
```

- Keep every file runnable standalone with a `main` / entry point.
- Update the directory tree & feature table in this README in the same PR.

</details>

---

## 🗺 Roadmap

- [x] Arrays, searching & all elementary sorts
- [x] Singly / doubly / circular / circular-doubly linked lists
- [x] Stacks & queues across array + linked-list backends (with GUIs)
- [x] Real-world stack & queue application suite
- [x] Trees: binary, BST, AVL + full traversals
- [x] Recursion: classic & advanced sets with menu + GUI
- [x] Hashing: probing, chaining, cuckoo, hopscotch
- [x] Graph representations with visualizations
- [x] Radix sort + GUI, NumPy fundamentals suite
- [x] Scala functional & OOP module
- [ ] ➕ Heap & Priority Queue implementations
- [ ] ➕ Graph traversals & shortest paths (BFS/DFS/Dijkstra/A*)
- [ ] ➕ Dynamic programming pattern library
- [ ] ➕ Time-complexity benchmark harness per module
- [ ] ➕ Unit tests for core data structures

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

```bash
# 1. Fork ➜ create a feature branch
git checkout -b feature/amazing-feature

# 2. Add your implementation under the right topic folder
#    (self-contained file, includes a runnable main)

# 3. Commit with a conventional message
git commit -m "feat(trees): add red-black tree deletion"

# 4. Push and open a Pull Request
git push origin feature/amazing-feature
```

**Guidelines** — one concept per file • match the folder's language • no build artifacts (`*.class`, `.scala-build/`, `__pycache__/` are git-ignored) • update this README's tree and roadmap in the same PR.

---

## 👤 Author

<div align="center">

**Leekhith Nunna**  
DSA & Programming Enthusiast • Amrita Vishwa Vidyapeetham

[![GitHub](https://img.shields.io/badge/GitHub-leekhithnunna-181717?style=for-the-badge&logo=github)](https://github.com/leekhithnunna)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/leekhithnunna/)

</div>

---

## 📄 License

Distributed under the **MIT License** — see [`LICENSE`](./LICENSE) for details.

## 🙏 Acknowledgments

- Amrita Vishwa Vidyapeetham coursework that inspired every module
- The open-source community references used while learning each topic

---

<div align="center">

### ⭐ Found this useful? Star the repo — it helps others find it!

**[⬆ Back to Top](#-dsa-all-codes)**

</div>
