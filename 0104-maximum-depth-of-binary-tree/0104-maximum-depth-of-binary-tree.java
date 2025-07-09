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
    static class Result {
        int max = 0;
    }

    static void helper(TreeNode node, int depth, Result result) {
        if (node == null) return;

        if (node.left == null && node.right == null) {
            result.max = Math.max(result.max, depth);
        }

        helper(node.left, depth + 1, result);
        helper(node.right, depth + 1, result);
    }

    public int maxDepth(TreeNode root) {
        Result result = new Result();
        helper(root, 1, result);
        return result.max;
    }
}
