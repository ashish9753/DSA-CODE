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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode m, TreeNode n) {
        if(root == null) return null;
        if(root == m || root == n) return root; 
        TreeNode left = lowestCommonAncestor(root.left, m, n);
        TreeNode right = lowestCommonAncestor(root.right, m,n);
        if(left != null && right != null) return root;
        if (left!= null) return left;
        else return right;
    }
}