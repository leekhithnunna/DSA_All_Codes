import java.util.Scanner;

class ArrayBinaryTree {
    private int[] tree;
    private int size;

    public ArrayBinaryTree(int capacity) {
        tree = new int[capacity];
        size = 0;
    }

    // Method to insert an element into the binary tree
    public void insert(int data) {
        if (size == tree.length) {
            System.out.println("The tree is full. Cannot insert more elements.");
            return;
        }
        tree[size] = data;
        size++;
    }

    // Method to get the index of the left child
    private int leftChild(int index) {
        int leftIndex = 2 * index + 1;
        if (leftIndex >= size) {
            return -1;
        }
        return leftIndex;
    }

    // Method to get the index of the right child
    private int rightChild(int index) {
        int rightIndex = 2 * index + 2;
        if (rightIndex >= size) {
            return -1;
        }
        return rightIndex;
    }

    // Method to perform inorder traversal of the binary tree
    public void inOrderTraversal(int index) {
        if (index < 0 || index >= size) {
            return;
        }
        inOrderTraversal(leftChild(index));
        System.out.print(tree[index] + " ");
        inOrderTraversal(rightChild(index));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the capacity of the binary tree: ");
        int capacity = scanner.nextInt();

        ArrayBinaryTree tree = new ArrayBinaryTree(capacity);

        System.out.println("Enter elements to insert into the binary tree (-1 to stop):");
        while (true) {
            int element = scanner.nextInt();
            if (element == -1) {
                break;
            }
            tree.insert(element);
        }

        System.out.print("Inorder traversal of the binary tree: ");
        tree.inOrderTraversal(0);
        System.out.println();
    }
}
