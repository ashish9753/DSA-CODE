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
        if(root == null) return root;

        if(root == p || root == q) return root;
        TreeNode lLCA = lowestCommonAncestor(root.left, p, q);
        TreeNode rLCA = lowestCommonAncestor(root.right, p, q);

        if(lLCA != null && rLCA != null) return root;
        else if(lLCA != null) return lLCA;
        else return rLCA;
    }
}