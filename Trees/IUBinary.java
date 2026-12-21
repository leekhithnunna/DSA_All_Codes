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

public class IUBinary {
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

    // Function to find the intersection of two binary trees
    public static TreeNode intersectionOfTrees(TreeNode root1, TreeNode root2) {
        TreeNode newRoot = null;

        while (root1 != null && root2 != null) {
            if (root1.data < root2.data) {
                root1 = root1.right;
            } else if (root1.data > root2.data) {
                root2 = root2.right;
            } else {
                newRoot = insertNode(newRoot, root1.data);
                root1 = root1.right;
                root2 = root2.right;
            }
        }

        return newRoot;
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

        System.out.print("Enter the number of nodes for the first tree: ");
        int n1 = scanner.nextInt();

        for (int i = 0; i < n1; i++) {
            System.out.print("Enter data for the first tree: ");
            int data = scanner.nextInt();
            root1 = insertNode(root1, data);
        }

        System.out.print("Enter the number of nodes for the second tree: ");
        int n2 = scanner.nextInt();

        for (int i = 0; i < n2; i++) {
            System.out.print("Enter data for the second tree: ");
            int data = scanner.nextInt();
            root2 = insertNode(root2, data);
        }

        TreeNode newRoot = intersectionOfTrees(root1, root2);
        System.out.print("Intersection of the two binary trees: ");
        inOrder(newRoot);
        System.out.println();

        scanner.close();
    }
}
