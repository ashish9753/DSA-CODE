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
    static int helper(TreeNode node, int sum) {
        if (node == null) return sum;

        // Check if left child is a leaf
        if (node.left != null && node.left.left == null && node.left.right == null) {
            sum += node.left.val;
        }

        sum = helper(node.left, sum);
        sum = helper(node.right, sum);

        return sum;
    }

    public int sumOfLeftLeaves(TreeNode root) {
        return helper(root, 0);
    }
}
