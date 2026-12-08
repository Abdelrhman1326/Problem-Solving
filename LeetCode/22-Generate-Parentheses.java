class Solution {
    public void genComb(int n, int usedOpens, int usedCloses,
    StringBuilder curr, List<String> combinations) {
        if (usedCloses > usedOpens) return;
        if (usedOpens > n/2 || usedCloses > n/2) return;
        if (usedOpens + usedCloses == n) {
            combinations.add(curr.toString());
            return;
        }

        // open
        curr.append("(");
        genComb(n, usedOpens + 1, usedCloses, curr, combinations);
        curr.deleteCharAt(curr.length() - 1);

        // close
        curr.append(")");
        genComb(n, usedOpens, usedCloses + 1, curr, combinations);
        curr.deleteCharAt(curr.length() - 1);
    }

    public List<String> generateParenthesis(int n) {
        List<String> combinations = new ArrayList<String>();
        genComb(2*n, 0, 0, new StringBuilder(""), combinations);
        return combinations;
    }
}