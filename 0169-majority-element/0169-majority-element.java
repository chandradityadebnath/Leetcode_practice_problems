class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int ans = nums[0];
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (count == 0) {
                ans = nums[i];
            }

            if (nums[i] == ans) {
                count = count + 1;
            } else {
                count = count - 1;
            }
        }

        return ans;
    }
}