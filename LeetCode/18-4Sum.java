import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        Set<List<Integer>> quadruplets = new HashSet<>();
        for (int left = 0; left < nums.length - 1; left++) {
            for (int right = left + 1; right < nums.length; right++) {
                for (int crawl = left + 1; crawl < right; crawl++) {
                    long find = (long) target - nums[left] - nums[crawl] - nums[right];
                    int lo = crawl + 1, hi = right - 1;
                    while (lo <= hi) {
                        int found = lo + (hi - lo) / 2;
                        if (find == nums[found]) {
                            quadruplets.add(
                                new ArrayList<>(List.of(
                                    nums[left], nums[crawl], nums[found], nums[right]
                                ))
                            );
                            break;
                        } else if (find < nums[found]) {
                            hi = found - 1;
                        } else {
                            lo = found + 1;
                        }
                    }
                }
            }
        }
        return new ArrayList<>(quadruplets);
    }
}