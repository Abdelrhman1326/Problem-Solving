class Solution {
    private boolean explore(char[][] board, String word,
    boolean[][] visited, StringBuilder curr, int x, int y) {
        curr.append(board[x][y]);
        visited[x][y] = true;

        if (curr.charAt(curr.length() - 1) != word.charAt(curr.length() - 1)) {
            curr.deleteCharAt(curr.length() - 1);
            visited[x][y] = false;
            return false;
        }
        if (curr.length() == word.length()) {
            return true;
        }

        // we have four possible moves, up down right left
        if (y > 0 && !visited[x][y - 1]
                && explore(board, word, visited, curr, x, y - 1)) return true;
        if (y < board[0].length - 1 && !visited[x][y + 1]
                && explore(board, word, visited, curr, x, y + 1)) return true;
        if (x > 0 && !visited[x - 1][y]
                && explore(board, word, visited, curr, x - 1, y)) return true;
        if (x < board.length - 1 && !visited[x + 1][y]
                && explore(board, word, visited, curr, x + 1, y)) return true;

        // backtrack
        curr.deleteCharAt(curr.length() - 1);
        visited[x][y] = false;
        return false;
    }

    public boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                if (explore(board, word, visited, new StringBuilder(""), x, y)) return true;
            }
        }
        return false;
    }
}