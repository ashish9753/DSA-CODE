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
    public int count = 0;

    public int[] helper(TreeNode root){
        if(root == null){
            return new int[] {0, 0};
        }

        int[] l = helper(root.left);
        int[] r = helper(root.right);

        int sum = l[0] + r[0] + root.val;
        int level = l[1] + r[1] + 1;

        int avg = sum / level;

        if(avg == root.val) count++; 

        return new int[] {sum, level};
    }
    public int averageOfSubtree(TreeNode root) {
        helper(root);
        return count;
    }
}