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
    public void insert(TreeNode root, TreeNode node){
        if(node.val > root.val){
            if (root.right != null){
                insert(root.right, node);
            }
            else root.right = node;
        }

        else if(node.val < root.val){
            if(root.left != null){
                insert(root.left, node);
            }
            else root.left = node;
        }
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode node = new TreeNode(val);
        if(root == null ) return node;
        insert(root, node);
        return root;
    }

}