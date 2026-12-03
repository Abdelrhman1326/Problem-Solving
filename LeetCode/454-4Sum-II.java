
class Solution {

    private void combinations(int[] nums1, int[] nums2, Map<Integer, Integer> mp) {
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                int sum = nums1[i] + nums2[j];
                mp.put(sum, mp.getOrDefault(sum, 0) + 1);
            }
        }
    }

    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> pair_sums1 = new HashMap<>();
        Map<Integer, Integer> pair_sums2 = new HashMap<>();

        combinations(nums1, nums2, pair_sums1);
        combinations(nums3, nums4, pair_sums2);

        int count = 0;
        for (Map.Entry<Integer, Integer> entry1 : pair_sums1.entrySet()) {
            Integer sum = entry1.getKey();
            Integer freq = entry1.getValue();

            while (freq > 0 && pair_sums2.containsKey(-sum)) {
                count += pair_sums2.get(-sum);
                freq--;
            }
        }

        return count;
    }
}
