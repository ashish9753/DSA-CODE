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
    static void helpher(TreeNode node, List<String>result, String s){
        if(node == null) return;
        if(!s.isEmpty()){
            s += "->";
        }
        s = s+node.val;
        if(node.left == null && node.right == null){
            result.add(s);
        }
        helpher(node.left, result, s);
        helpher(node.right, result, s);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        String s = "";
        helpher(root, result, s);
        return result;
    }
}