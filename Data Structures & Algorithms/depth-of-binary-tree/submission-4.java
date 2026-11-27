
class Solution {
    public int maxDepth(TreeNode root) {

        if(root == null) return 0;

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        int result = 1 + Math.max(leftDepth , rightDepth);

        return result;

    }
}
