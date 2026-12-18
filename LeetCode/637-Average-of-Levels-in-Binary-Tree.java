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
    public List<Double> bfs(TreeNode node) {
        List<Double> averages = new ArrayList<Double>();
        if (node == null) return averages;
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(node);
        while (queue.size() != 0) {
            // all the current nodes in the queue are of the same level
            double sum = 0.0;
            int count = queue.size();
            // level pouring
            for (int i = 0; i < count; i++) {
                TreeNode currentNode = queue.poll();
                sum += currentNode.val;
                // add next level nodes for future exploration
                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }
            averages.add(sum / count);
        }
        return averages;
    }

    public List<Double> averageOfLevels(TreeNode root) {
        return bfs(root);
    }
}