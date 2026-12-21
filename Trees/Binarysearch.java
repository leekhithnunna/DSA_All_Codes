import java.util.LinkedList;
import java.util.Queue;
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

public class Binarysearch {
    // Function to insert a node in a binary tree
    public static TreeNode insertNode(TreeNode root, int data) {
        if (root == null) {
            return new TreeNode(data);
        }

        if (data < root.data) {
            root.left = insertNode(root.left, data);
        } else {
            root.right = insertNode(root.right, data);
        }
        return root;
    }

    // Function to calculate the height of the tree
    public static int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // Function to check if a binary tree is complete
    public static boolean isComplete(TreeNode root) {
        if (root == null) {
            return true;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean end = false;

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.left != null) {
                if (end) return false; // If we have already seen a non-full node
                queue.add(current.left);
            } else {
                end = true; // No left child means no more children should be added
            }

            if (current.right != null) {
                if (end) return false; // If we have already seen a non-full node
                queue.add(current.right);
            } else {
                end = true; // No right child means no more children should be added
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TreeNode root = null;

        System.out.print("Enter the number of nodes: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter data: ");
            int data = scanner.nextInt();
            root = insertNode(root, data);
        }

        if (isComplete(root)) {
            System.out.println("The binary tree is complete.");
        } else {
            System.out.println("The binary tree is not complete.");
        }

        scanner.close();
    }
}
