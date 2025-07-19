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
    static void helper(TreeNode node, List<List<Integer>> result, int targetSum, List<Integer> temp, int sum) {
        if (node == null) return;

        sum += node.val;
        temp.add(node.val);
        if (node.left == null && node.right == null && sum == targetSum) {
            result.add(new ArrayList<>(temp));
        }

        helper(node.left, result, targetSum, temp, sum);
        helper(node.right, result, targetSum, temp, sum);
        temp.remove(temp.size() - 1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        helper(root, result, targetSum, new ArrayList<>(), 0);
        return result;
    }
}
