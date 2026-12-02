class Solution {
    private void rec(
        int[] candidates, int target, int index,
        List<List<Integer>> out,
        ArrayList<Integer> comb, int sum
    ) {
        if (sum == target) {
            out.add(new ArrayList<>(comb));
            return;
        }

        if (sum > target || index == candidates.length)
            return;

        // Take: stay at the same index (unlimited reuse)
        comb.add(candidates[index]);
        rec(candidates, target, index, out, comb,
            sum + candidates[index]);
        comb.remove(comb.size() - 1);

        // Skip: move to the next candidate
        rec(candidates, target, index + 1, out, comb, sum);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> out = new ArrayList<>();
        rec(candidates, target, 0, out, new ArrayList<>(), 0);
        return out;
    }
}