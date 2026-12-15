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
    private void dfs(TreeNode node, int currentDepth, int[] minimumDepth) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            minimumDepth[0] = Math.min(minimumDepth[0], currentDepth);
            return;
        }

        dfs(node.left, currentDepth + 1, minimumDepth);
        dfs(node.right, currentDepth + 1, minimumDepth);
    }

    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        int[] minimumDepth = { Integer.MAX_VALUE };
        dfs(root, 1, minimumDepth);
        return minimumDepth[0];
    }
}