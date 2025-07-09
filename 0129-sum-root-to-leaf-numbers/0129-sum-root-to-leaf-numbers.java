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
    static void helpher(TreeNode node, int[] ans, int sum) {
        if (node == null) return;
        sum = sum * 10 + node.val;
        if (node.left == null && node.right == null) {
            ans[0] += sum;
            return;
        }
        helpher(node.left, ans, sum);
        helpher(node.right, ans, sum);
    }

    public int sumNumbers(TreeNode root) {
        int[] res = new int[1];
        helpher(root, res, 0);
        return res[0];
    }
}