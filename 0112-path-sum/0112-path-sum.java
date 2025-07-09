class Solution {
    static boolean helper(TreeNode node, int currSum, int targetSum) {
        if (node == null) return false;

        currSum += node.val;
        if (node.left == null && node.right == null) {
            return currSum == targetSum;
        }
        return helper(node.left, currSum, targetSum) || helper(node.right, currSum, targetSum);
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return helper(root, 0, targetSum);
    }
}
