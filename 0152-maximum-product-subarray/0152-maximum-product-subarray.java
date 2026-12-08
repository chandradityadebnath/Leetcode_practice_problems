class Solution {
    public int maxProduct(int[] nums) {
        int currentMax = nums[0];
        int currentMin = nums[0];
        int result = nums[0];


        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];

            if (curr < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            if (currentMax * curr > curr) {
                currentMax = currentMax * curr;
            } else {
                currentMax = curr;
            }

            if (currentMin * curr < curr) {
                currentMin = currentMin * curr;
            } else {
                currentMin = curr;
            }

            if (currentMax > result) {
                result = currentMax;
            }
        }

        return result;
    }
}