import java.util.Arrays;

class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        //Handle edge cases where the array is null or empty
        
        
        
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        // Sort the array lexicographically (alphabetically)
        Arrays.sort(strs);
        
        // Take the first and last strings after sorting
        String first = strs[0];
        String last = strs[strs.length - 1];
        int index = 0;
        
        // Compare characters of the first and last strings
        while (index < first.length() && index < last.length()) {
            if (first.charAt(index) == last.charAt(index)) {
                index++;
            } else {
                break;
            }
        }
        
        // Return the matching prefix substring
        return first.substring(0, index);
    }
}
