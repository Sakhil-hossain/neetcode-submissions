
class Solution {  
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {


        // If subRoot is null, it is a subtree
        if (subRoot == null) {
            return true;
        }

        // If root is null but subRoot is not
        if (root == null) {
            return false;
        }

        // Check whether both trees are identical
        if (isSameTree(root, subRoot)) {
            return true;
        }

        // Search in left or right subtree
        return isSubtree(root.left, subRoot) ||
               isSubtree(root.right, subRoot);
    }


    public boolean isSameTree(TreeNode p, TreeNode q) {

        // Both nodes are null
        if (p == null && q == null) {
            return true;
        }

        // One node is null
        if (p == null || q == null) {
            return false;
        }

        // Values are different
        if (p.val != q.val) {
            return false;
        }

        // Compare left and right
        return isSameTree(p.left, q.left) &&
               isSameTree(p.right, q.right);
    }

    }

