import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        
        // Sort the array to use the two-pointer technique
        Arrays.sort(nums);
        
        for (int i = 0; i < n - 2; i++) {
            // Skip duplicate values for the first element
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            // Two pointer initialization with proper types
            int j = i + 1;
            int k = n - 1;
            
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                
                if (sum == 0) {
                    // Corrected typo from Array to Arrays
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    
                    // Skip duplicate for 2nd element
                    while (j < k && nums[j] == nums[j + 1]) {
                        j++;
                    }
                    // Skip duplicate for 3rd element
                    while (j < k && nums[k] == nums[k - 1]) {
                        k--;
                    }
                    
                    // Moving pointers inwards after finding a valid triplet
                    j++;
                    k--;
                } else if (sum < 0) {
                    j++;
                } else {
                    k--;
                }
            }
        }
        return result;
    }
}
