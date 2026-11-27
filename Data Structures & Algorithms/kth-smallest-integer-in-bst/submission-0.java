
class Solution {
    public int kthSmallest(TreeNode root, int k) {

         Stack<TreeNode> stack = new Stack<>();

        while (root != null || !stack.isEmpty()) {

            // Step 1: Go as far left as possible
            while (root != null) {
                stack.push(root);
                root = root.left;
            }

            // Step 2: Visit the smallest available node
            root = stack.pop();

            k--;

            // Step 3: Check whether this is the kth node
            if (k == 0) {
                return root.val;
            }

            // Step 4: Move to the right subtree
            root = root.right;
        }

        return -1;
        
    }
}
