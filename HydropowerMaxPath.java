class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class HydropowerMaxPath {

    static int maxPower = Integer.MIN_VALUE;  // Global maximum

    public static int maxPathSum(TreeNode root) {
        dfs(root);
        return maxPower;
    }

    private static int dfs(TreeNode node) {
        if (node == null) return 0;

        // Ignore negative contributions
        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));

        // Current path including both children
        int currentPath = node.val + left + right;

        // Update global maximum
        maxPower = Math.max(maxPower, currentPath);

        // Return best single path to parent
        return node.val + Math.max(left, right);
    }

    // Driver Code
    public static void main(String[] args) {

        // Example 1: [1,2,3]
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);

        System.out.println("Maximum Power Output (Example 1): " + maxPathSum(root1));
        // Expected Output: 6

        // Example 2: [-10,9,20,null,null,15,7]
        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);

        maxPower = Integer.MIN_VALUE; // Reset before second test
        System.out.println("Maximum Power Output (Example 2): " + maxPathSum(root2));
        // Expected Output: 42
    }
}
