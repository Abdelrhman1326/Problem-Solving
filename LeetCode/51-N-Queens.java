class Solution {
    private List<List<Boolean>> copy(List<List<Boolean>> b) {
        List<List<Boolean>> c = new ArrayList<>();
        for (List<Boolean> row : b) c.add(new ArrayList<>(row));
        return c;
    }

    private void solve(
        int n, int q, List<List<Boolean>> blocked,
        List<List<String>> solutions, List<List<String>> solution
    ) {
        if (q == n) {
            List<String> rows = new ArrayList<>();
            for (List<String> row : solution) rows.add(String.join("", row));
            solutions.add(rows);
            return;
        }

        int i = q; // queen q goes in row q
        for (int j = 0; j < n; j++) {
            if (!blocked.get(i).get(j)) {
                solution.get(i).set(j, "Q"); // update solution

                List<List<Boolean>> next = copy(blocked);
                for (int bi = 0; bi < n; bi++) next.get(bi).set(j, true); // column
                for (int bj = 0; bj < n; bj++) next.get(i).set(bj, true); // row
                for (int d = 0; i + d < n && j + d < n; d++) next.get(i + d).set(j + d, true); // down-right
                for (int d = 0; i - d >= 0 && j - d >= 0; d++) next.get(i - d).set(j - d, true); // up-left
                for (int d = 0; i + d < n && j - d >= 0; d++) next.get(i + d).set(j - d, true); // down-left
                for (int d = 0; i - d >= 0 && j + d < n; d++) next.get(i - d).set(j + d, true); // up-right

                // rec call
                solve(n, q + 1, next, solutions, solution);
                // backtrack
                solution.get(i).set(j, ".");
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        List<List<Boolean>> blocked = new ArrayList<>();
        List<List<String>> solution = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Boolean> b = new ArrayList<>();
            List<String> s = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                b.add(false);
                s.add(".");
            }
            blocked.add(b);
            solution.add(s);
        }
        solve(n, 0, blocked, solutions, solution);
        return solutions;
    }
}