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
    void helper(TreeNode root, List<String> result, String s){
        if(root == null) return;
        if(!s.isEmpty()){
            s = s+"->";
        }
        s = s+root.val;
        if(root.left == null && root.right == null){
            result.add(s);
        }
        helper(root.left, result, s);
        helper(root.right, result, s);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        String s = "";
        helper(root, result, s);
        return result;
    }
}