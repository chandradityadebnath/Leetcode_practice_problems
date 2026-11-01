class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int currentCount = 0;
        
        for (int num : nums) {
            if (num == 1) {
                currentCount++;
                // Dynamically track the highest streak seen so far
                if (currentCount > maxCount) {
                    maxCount = currentCount;
                }
            } else {
                // Reset the streak counter when a 0 is hit
                currentCount = 0;
            }
        }
        
        return maxCount;
    }
}
