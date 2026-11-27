
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {

        // Base condition: node not found
        if (root == null) {
            return null;
        }

        // Search in the left subtree
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }

        // Search in the right subtree
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }

        // Node found
        else {

            // Case 1: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 2: No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Node has two children

            // Find the smallest node in the right subtree
            TreeNode successor = root.right;

            while (successor.left != null) {
                successor = successor.left;
            }

            // Replace current node's value
            root.val = successor.val;

            // Delete the inorder successor
            root.right = deleteNode(root.right, successor.val);
        }

        return root;
        
    }
}