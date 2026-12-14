class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum=nums[0];
        int maximumSum=nums[0];
       
        int n=nums.length;
        for(int i=1;i<n;i++){
            currentSum=Math.max(nums[i],currentSum+nums[i]);
            maximumSum=Math.max(maximumSum,currentSum);
            
        } return maximumSum;
        
    }
}