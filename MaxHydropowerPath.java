class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class MaxHydropowerPath {

    static int maxSum = Integer.MIN_VALUE; // Global maximum

    public static int findMaxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    private static int dfs(TreeNode node) {
        if (node == null) return 0;

        // Get maximum contribution from left and right (ignore negatives)
        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));

        // Path passing through this node
        int currentPathSum = node.val + left + right;

        // Update global maximum
        maxSum = Math.max(maxSum, currentPathSum);

        // Return best path extending to parent
        return node.val + Math.max(left, right);
    }

    public static void main(String[] args) {

        // Example 1
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);

        System.out.println("Maximum Path Sum (Example 1): " + findMaxPathSum(root1)); // 6

        // Example 2
        maxSum = Integer.MIN_VALUE; // Reset before reuse
        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);

        System.out.println("Maximum Path Sum (Example 2): " + findMaxPathSum(root2)); // 42
    }
}
