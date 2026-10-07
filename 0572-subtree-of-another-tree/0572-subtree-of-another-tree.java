class Solution {
    public String s1 = "";
    public String s2 = "";

    public void preOrder(TreeNode root, int w) {
        if (root == null) {
            if (w == 0) {
                s1 += "N,";
            } else {
                s2 += "N,";
            }
            return;
        }

        if (w == 0) {
            s1 += "," + root.val + ",";
        } else {
            s2 += "," + root.val + ",";
        }

        preOrder(root.left, w);
        preOrder(root.right, w);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        preOrder(root, 0);
        preOrder(subRoot, 1);

        System.out.println(s1);
        System.out.println(s2);

        return s1.contains(s2);
    }
}