import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        if (nums == null || nums.length < 4) {
            return ans;
        }

        Arrays.sort(nums);
        int n = nums.length;
        long targetSum = (long) target;

        for (int i = 0; i <= n - 4; i = i + 1) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j <= n - 3; j = j + 1) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i] + (long) nums[j] + (long) nums[left] + (long) nums[right];

                    if (sum == targetSum) {
                        List<Integer> quad = new ArrayList<>();
                        quad.add(nums[i]);
                        quad.add(nums[j]);
                        quad.add(nums[left]);
                        quad.add(nums[right]);
                        ans.add(quad);

                        int prevLeft = nums[left];
                        while (left < right && nums[left] == prevLeft) {
                            left = left + 1;
                        }

                        int prevRight = nums[right];
                        while (left < right && nums[right] == prevRight) {
                            right = right - 1;
                        }
                    } else if (sum < targetSum) {
                        left = left + 1;
                    } else {
                        right = right - 1;
                    }
                }
            }
        }

        return ans;
    }
}