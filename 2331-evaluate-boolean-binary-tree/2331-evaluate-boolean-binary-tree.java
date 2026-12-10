/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int helper(TreeNode root){
        if(root.left == null && root.right == null) return root.val;

        if(root.val == 2){
            int left = helper(root.left);
            int right = helper(root.right);

            if(left == 1 || right == 1) return 1;
            else return 0;
        }
        else{
            int left = helper(root.left);
            int right = helper(root.right);

            if(left == 1 && right == 1) return 1;
            else return 0;
        }


    }
    public boolean evaluateTree(TreeNode root) {
        int val = helper(root);
        if(val == 0) return false;
        return true;
    }
}