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
    public void helper(TreeNode root, List<Integer> result){
        if(root == null) return;

        if(root.left == null && root.right == null) result.add(root.val);

        helper(root.left, result);
        helper(root.right, result);
    }
    
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> result = new ArrayList<>();
        List<Integer> result1 = new ArrayList<>();

        helper(root1, result);
        helper(root2, result1);

        if(result.size() != result1.size()) return false;

        return result.equals(result1);
    }
}