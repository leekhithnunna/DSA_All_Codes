import java.util.LinkedList;
import java.util.Queue;

class TreeNode {
    int data;
    TreeNode left, right;

    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinaryLL {
    TreeNode root;

    public BinaryLL() {
        root = null;
    }

    // Function to insert a new node in the binary tree
    public void insert(int data) {
        TreeNode newNode = new TreeNode(data);
        if (root == null) {
            root = newNode;
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode temp = queue.poll();

            if (temp.left == null) {
                temp.left = newNode;
                break;
            } else {
                queue.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = newNode;
                break;
            } else {
                queue.add(temp.right);
            }
        }
    }

    // Function to perform inorder traversal
    public void inOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }

    public static void main(String[] args) {
        BinaryLL tree = new BinaryLL();
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        for (int value : arr) {
            tree.insert(value);
        }

        System.out.print("Inorder traversal of the binary tree: ");
        tree.inOrder(tree.root);
        System.out.println();
    }
}
