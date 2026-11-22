class Solution {
    public int[] plusOne(int[] digits) {
        
        // Start from the rightmost digit                                                                  
        for (int i = digits.length - 1; i >= 0; i--) {
            
            
            // If the current digit is less than 9, increment it and return
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            
            // If the digit is 9, it becomes 0 (carry over to next iteration)
            digits[i] = 0;
        }
        
        // If the loop finishes, it means all digits were 9 (e.g., [9, 9, 9] ->)
        // We need an extra digit at the front (e.g., [1, 0, 0, 0])
        int[] newDigits = new int[digits.length + 1];
        newDigits[0] = 1; // By default, all other elements are initialized to 0 in Java
        
        return newDigits;
    }
}
