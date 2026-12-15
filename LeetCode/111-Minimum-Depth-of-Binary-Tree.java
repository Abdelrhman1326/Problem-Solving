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
    int min_depth = Integer.MAX_VALUE;

    private void dfs(TreeNode node, int depth) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            this.min_depth = Math.min(this.min_depth, depth);
            return;
        }

        dfs(node.left, depth + 1);
        dfs(node.right, depth + 1);
    }

    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        dfs(root, 1);
        return this.min_depth;
    }
}