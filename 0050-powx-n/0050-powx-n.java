class Solution {
    public double myPow(double x, int n) {
        long N = n;
        
        
        // Track if the original exponent was negative
        
        boolean isNegative = N < 0;
        if (isNegative) {
            N = -N;
        }

        double ans = 1.0;
        double currentProduct = x;

        // Binary Exponentiation
        while (N > 0) {
            if (N % 2 == 1) {
                ans = ans * currentProduct;
            }
            currentProduct = currentProduct * currentProduct;
            N = N / 2;
        }

        // Apply the negative exponent inversion at the very end to protect precision
        return isNegative ? 1.0 / ans : ans;
    }
}
