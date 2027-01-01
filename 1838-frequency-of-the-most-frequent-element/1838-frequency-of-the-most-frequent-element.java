import java.util.Arrays;

class Solution {
    public int maxFrequency(int[] nums, int k) {
        // Step 1: Sort the array to group closest smaller elements together
        Arrays.sort(nums);
        
        int left = 0;
        long currentSum = 0;
        int maxFreq = 0;
        
        // Step 2: Expand the window using the right pointer
        for (int right = 0; right < nums.length; right++) {
            long target = nums[right];
            currentSum += target;
            
            // Step 3: If operations needed > k, shrink the window from the left
            while ((right - left + 1) * target - currentSum > k) {
                currentSum -= nums[left];
                left++;
            }
            
            // Step 4: Record the maximum valid window size
            maxFreq = Math.max(maxFreq, right - left + 1);
        }
        
        return maxFreq;
    }
}
