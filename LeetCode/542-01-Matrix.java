class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length; int m = mat[0].length;
        int[][] dis = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 1) dis[i][j] = -1; // not reached yet
                else dis[i][j] = 0; // the nearest 0 from a 0 is itself; dis = 0
            }
        }

        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (dis[i][j] == 0) {
                    queue.add(new int[]{i, j}); // BFS source
                }
            }
        }

        int[][] dir = new int[][]{{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] source = queue.poll();
            int row = source[0]; int col = source[1];

            for (int i = 0; i < dir.length; i++) {
                int r = row + dir[i][0]; int c = col + dir[i][1];
                if (r < 0 || r > n - 1 || c < 0 || c > m - 1) continue;
                if (dis[r][c] != -1) continue; // already has distance
                
                dis[r][c] = dis[row][col] + 1;
                queue.offer(new int[]{r, c}); // new source, maybe another 1 can reach 0 through another this 1
            }
        }

        return dis;
    }
}