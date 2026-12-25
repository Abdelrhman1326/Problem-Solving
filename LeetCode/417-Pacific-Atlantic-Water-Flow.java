class Solution {
    private int[][] transitions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private boolean isValidCell(int[][] heights, int i, int j) {
        return i >= 0 && j >= 0 && i < heights.length && j < heights[0].length;
    }

    private void dfs(int[][] heights, boolean[][] visited, int i, int j) {
        if (visited[i][j]) return;
        visited[i][j] = true;

        // neighbor must be >= current
        for (int t = 0; t < 4; t++) {
            int newI = i + transitions[t][0];
            int newJ = j + transitions[t][1];
            if (!isValidCell(heights, newI, newJ)) continue;
            if (heights[newI][newJ] >= heights[i][j])
                dfs(heights, visited, newI, newJ);
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            dfs(heights, pacific, i, 0);       // left edge
            dfs(heights, atlantic, i, n - 1);  // right edge
        }
        for (int j = 0; j < n; j++) {
            dfs(heights, pacific, 0, j);       // top edge
            dfs(heights, atlantic, m - 1, j);  // bottom edge
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j])
                    result.add(List.of(i, j));
            }
        }
        return result;
    }
}