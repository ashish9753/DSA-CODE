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
        s = (char)(node.val + 'a') + s;
        if(node.left == null && node.right == null){
            result.add(s);
            return;

        }
        helpher(node.left, result, s);
        helpher(node.right, result, s);
    }
    public String smallestFromLeaf(TreeNode root) {
        List<String> result = new ArrayList<>();
        helpher(root, result, "");
        Collections.sort(result); // Smallest will be first
        return result.get(0);
    }
}