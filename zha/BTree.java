package zha;
import java.util.Stack;

public class BTree {
    public static void main(String[] args) {
        // Example usage
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        preOrderRecursive(root);
        preOrderIterative(root);
    }

    public static void preOrderRecursive(TreeNode root) {
        if (root == null)
            return;
        System.out.print(root.val + " "); // 访问根节点
        preOrderRecursive(root.left); // 遍历左子树
        preOrderRecursive(root.right); // 遍历右子树
    }

    public static void preOrderIterative(TreeNode root) {
        if (root == null)
            return;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            System.out.print(node.val + " ");
            // 右子树先入栈（保证左子树先出栈）
            if (node.right != null)
                stack.push(node.right);
            if (node.left != null)
                stack.push(node.left);
        }
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}