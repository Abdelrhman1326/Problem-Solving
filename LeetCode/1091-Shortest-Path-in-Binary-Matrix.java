class Solution {
    private final int[][] directions = {
        {1, 0}, {0, 1}, {1, 1}, {-1, -1},
        {-1, 0}, {0, -1}, {-1, 1}, {1, -1}
    };

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if (grid[0][0] == 1 || grid[n-1][n-1] == 1)
            return -1;

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        visited[0][0] = true;
        queue.offer(new int[]{0, 0});

        int steps = 1;
        int[] final_point = {n - 1, n - 1};

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int k = 0; k < size; k++) {
                int[] curr = queue.poll();

                if (curr[0] == final_point[0] &&
                    curr[1] == final_point[1])
                    return steps;

                for (int i = 0; i < directions.length; i++) {
                    int new_i = curr[0] + directions[i][0];
                    int new_j = curr[1] + directions[i][1];

                    if (new_i >= 0 && new_j >= 0 &&
                        new_i < n && new_j < n) {

                        if (!visited[new_i][new_j] &&
                            grid[new_i][new_j] == 0) {

                            visited[new_i][new_j] = true;
                            queue.offer(new int[]{new_i, new_j});
                        }
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}