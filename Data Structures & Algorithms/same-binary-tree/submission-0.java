

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        // check both null is null
        if( p == null && q == null){
            return true;
        }

        // check one node is null
        if(p == null || q == null){
            return false;
        }

        // check both node value
        if(p.val != q.val){
            return false;
        }

        // check left and right subtree
        return isSameTree( p.left , q.left)  && isSameTree(p.right , q.right);
        
    }
}
