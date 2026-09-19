/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;

        if(root == p || root == q) return root;

        TreeNode left_LCA = lowestCommonAncestor(root.left, p, q);
        TreeNode right_LCA = lowestCommonAncestor(root.right, p, q);

        if(left_LCA != null && right_LCA != null) return root;
        else if(left_LCA == null) return right_LCA;
        else return left_LCA;
        
    }
}