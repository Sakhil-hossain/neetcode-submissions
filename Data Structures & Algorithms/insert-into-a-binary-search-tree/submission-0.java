
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {

          // If the current position is empty
        if (root == null) {
            return new TreeNode(val);
        }

        // If val is smaller, go to the left subtree
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        }

        // If val is greater, go to the right subtree
        else {
            root.right = insertIntoBST(root.right, val);
        }

        return root;
        
    }
}