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
    class Pair{
        TreeNode node;
        int index;

        Pair(TreeNode node, int index){
            this.node = node;
            this.index = index;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null ) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        int maxWidth = 0;

        while(!q.isEmpty()){
            int start = q.peek().index;
            int end = q.peek().index;

            int size = q.size();

            for(int i = 0; i<size; i++){
                Pair curr = q.poll();
                end = curr.index;

                if(curr.node.left != null){
                    q.offer(new Pair(curr.node.left, curr.index * 2 + 1));
                }

                if (curr.node.right != null) {
                    q.offer(new Pair(curr.node.right, curr.index * 2 + 2));
                }
            }
            maxWidth = Math.max(maxWidth, (int)(end - start + 1));
        }
        return maxWidth;
    }
}