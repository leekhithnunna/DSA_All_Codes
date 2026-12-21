import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinarySearchTree {
    Node root;

    public BinarySearchTree() {
        root = null;
    }

    // Function to insert a node in the binary search tree
    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }

        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    // Function to find the minimum value in the binary search tree
    public int findMin() {
        return findMinRec(root);
    }

    private int findMinRec(Node root) {
        if (root == null) {
            return -1;
        }

        while (root.left != null) {
            root = root.left;
        }

        return root.data;
    }

    // Function to find the maximum value in the binary search tree
    public int findMax() {
        return findMaxRec(root);
    }

    private int findMaxRec(Node root) {
        if (root == null) {
            return -1;
        }

        while (root.right != null) {
            root = root.right;
        }

        return root.data;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of nodes: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter data: ");
            int data = scanner.nextInt();
            bst.insert(data);
        }

        System.out.println("Minimum value in the binary search tree: " + bst.findMin());
        System.out.println("Maximum value in the binary search tree: " + bst.findMax());

        scanner.close();
    }
}
