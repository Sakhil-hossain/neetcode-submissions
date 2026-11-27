
class Solution {
   
    public int rob(TreeNode root) {

        int[] result = dfs(root);

        return Math.max(result[0], result[1]);
    }

    private int[] dfs(TreeNode node) {

        // Base case
        if (node == null) {
            return new int[]{0, 0};
        }

        // Get results from left and right subtrees
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        // Case 1: Rob current node
        int rob = node.val + left[1] + right[1];

        // Case 2: Skip current node
        int skip = Math.max(left[0], left[1])
                 + Math.max(right[0], right[1]);

        return new int[]{rob, skip};
    }
}