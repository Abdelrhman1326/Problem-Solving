class Solution {
    public int dfs(int[][] grid, boolean[][] visited, int[][] transitions, int i, int j) {
        if (i < 0 || j < 0 || i > grid.length - 1 || j > grid[i].length - 1) return 0;
        if (grid[i][j] == 0 || visited[i][j]) return 0;

        visited[i][j] = true;
        int area = 1;

        for (int x = 0; x < transitions.length; x++) {
            int x_transition = transitions[x][0]; int y_transition = transitions[x][1];
            area += dfs(grid, visited, transitions, i + x_transition, j + y_transition);
        }

        return area;
    }

    public int maxAreaOfIsland(int[][] grid) {
        // non-connected graphs on an adjacancy list.

        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int[][] transitions = { {0, 1}, {1, 0}, {0, -1}, {-1, 0} };
        int count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    count = Math.max(count, dfs(grid, visited, transitions, i, j));
                }
            }
        }

        return count;
    }
}