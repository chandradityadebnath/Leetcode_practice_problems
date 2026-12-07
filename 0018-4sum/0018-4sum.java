import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        // Step 1: Sort the array to use the two-pointer approach
        Arrays.sort(nums);

        // Step 2: First loop for the first element (i)
        for (int i = 0; i < n; i++) {
            // Optimization 1: Skip duplicate values for i
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Step 3: Second loop for the second element (j)
            for (int j = i + 1; j < n; ) {
                // Step 4: Two-pointer approach for the remaining two elements (p and q)
                int p = j + 1;
                int q = n - 1;

                while (p < q) {
                    // Use long to prevent integer overflow
                    long sum = (long) nums[i] + nums[j] + nums[p] + nums[q];

                    if (sum < target) {
                        p++;
                    } else if (sum > target) {
                        q--;
                    } else {
                        // Found a valid quadruplet
                        ans.add(Arrays.asList(nums[i], nums[j], nums[p], nums[q]));
                        p++;
                        q--;

                        // Optimization 3: Skip duplicate values for p
                        while (p < q && nums[p] == nums[p - 1]) {
                            p++;
                        }
                    }
                }

                // Optimization 2: Advance j and skip duplicate values
                j++;
                while (j < n && nums[j] == nums[j - 1]) {
                    j++;
                }
            }
        }

        return ans;
    }
}