/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    private Map<Node, Node> clones = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null) return null;
        if (clones.containsKey(node)) return clones.get(node);

        ArrayList<Node> neighbors_copy = new ArrayList<>();
        Node copy = new Node(node.val, neighbors_copy);
        clones.put(node, copy);

        for (Node child : node.neighbors) {
            neighbors_copy.add(cloneGraph(child));
        }
        
        return copy;
    }
}