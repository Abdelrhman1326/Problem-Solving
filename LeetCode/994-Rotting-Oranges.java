class Solution {
    private record Pair<T, U>(T first, U second) {}
    private int[][] transitions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int time = 0;
        Deque<Pair<Integer, Integer>> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) { // possible neighbors rotting
                    queue.add(new Pair<Integer, Integer>(i, j));
                }
            }
        }

        while (!queue.isEmpty()) {
            boolean newTransitionsAdded = false;
            for (int size = queue.size(); size > 0; size--) {
                int x = queue.getFirst().first;
                int y = queue.getFirst().second;
                queue.poll();

                for (int t = 0; t < 4; t++) {
                    int new_x = x + transitions[t][0];
                    int new_y = y + transitions[t][1];
                    if (new_x > n - 1 || new_y > m - 1 || new_x < 0 || new_y < 0)
                        continue; // invalid transitions

                    if (grid[new_x][new_y] == 1) { // valid BFS transition
                        newTransitionsAdded = true;
                        grid[new_x][new_y] = 2;
                        queue.add(new Pair<Integer, Integer>(new_x, new_y));
                    }
                }
            }

            if (newTransitionsAdded)
                time++;
        }
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) { // unreachable orange
                    return -1;
                }
            }
        }
        return time;
    }
}