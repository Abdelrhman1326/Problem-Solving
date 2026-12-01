class Solution {
    private void rec(int[] nums, List<List<Integer>> ans,
            int[] vis, ArrayList<Integer> curr) {

        if (curr.size() == nums.length) {
            if (!ans.contains(curr))
                ans.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            boolean cont = false;
            for (int j = 0; j < nums.length; j++) {
                if (vis[j] == i) { cont = true; break; }
            }
            if (cont) continue;

            // leave or take
            curr.add(nums[i]);
            vis[curr.size() - 1] = i;
            rec(nums, ans, vis, curr);
            vis[curr.size() - 1] = -1;
            curr.remove(curr.size() - 1);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        List<List<Integer>> ans = new ArrayList<>();
        int[] vis = new int[nums.length]; Arrays.fill(vis, -1);
        rec(nums, ans, vis, new ArrayList<>());
        return ans;
    }
}