import java.util.*;

class Solution {
    public void dfs(int i, List<List<Integer>> graph, int destination, boolean[] visited) {
        for (int j = 0; j < graph.get(i).size(); j++) {
            int next = graph.get(i).get(j);
            if (visited[next]) continue;
            visited[next] = true;
            if (next == destination) return;
            dfs(next, graph, destination, visited);
        }
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        boolean[] visited = new boolean[n];
        visited[source] = true;
        dfs(source, graph, destination, visited);
        return visited[destination];
    }
}