import java.util.Scanner;

class TreeNode {
    int data;
    TreeNode left, right;

    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class UIBinary {
    // Function to insert a node in a binary tree
    public static TreeNode insertNode(TreeNode root, int data) {
        if (root == null) {
            return new TreeNode(data);
        } else if (data < root.data) {
            root.left = insertNode(root.left, data);
        } else {
            root.right = insertNode(root.right, data);
        }
        return root;
    }

    // Function to find the union of two binary trees
    public static TreeNode unionOfTrees(TreeNode root1, TreeNode root2) {
        TreeNode newRoot = null;

        // Insert nodes from the first tree
        newRoot = insertAll(newRoot, root1);
        // Insert nodes from the second tree
        newRoot = insertAll(newRoot, root2);

        return newRoot;
    }

    // Helper function to insert all nodes from a tree
    private static TreeNode insertAll(TreeNode root, TreeNode tree) {
        if (tree == null) return root;
        root = insertNode(root, tree.data);
        root = insertAll(root, tree.left);
        root = insertAll(root, tree.right);
        return root;
    }

    // Function to print the binary tree in order
    public static void inOrder(TreeNode root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TreeNode root1 = null;
        TreeNode root2 = null;
        int data;

        System.out.print("Enter the number of nodes for the first tree: ");
        int n1 = scanner.nextInt();

        for (int i = 0; i < n1; i++) {
            System.out.print("Enter data for the first tree: ");
            data = scanner.nextInt();
            root1 = insertNode(root1, data);
        }

        System.out.print("Enter the number of nodes for the second tree: ");
        int n2 = scanner.nextInt();

        for (int i = 0; i < n2; i++) {
            System.out.print("Enter data for the second tree: ");
            data = scanner.nextInt();
            root2 = insertNode(root2, data);
        }

        TreeNode newRoot = unionOfTrees(root1, root2);
        System.out.print("Union of the two binary trees: ");
        inOrder(newRoot);
        System.out.println();
        
        scanner.close();
    }
}
