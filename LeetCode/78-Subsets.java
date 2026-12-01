class Solution {
    private void rec(int[] nums, List<List<Integer>> subsets, ArrayList<Integer> curr, int startIndex) {
        if (curr.size() > nums.length || startIndex > nums.length) return;
        subsets.add(new ArrayList<Integer>(curr));

        for (int i = startIndex; i < nums.length; i++) {
            if (curr.contains(nums[i])) continue;

            curr.add(nums[i]);
            rec(nums, subsets, curr, i + 1);
            curr.remove(curr.size() - 1);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> subsets = new ArrayList<>();
        rec(nums, subsets, new ArrayList(), 0);
        return subsets;
    }
}