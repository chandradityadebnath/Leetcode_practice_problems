class Solution {
    public double myPow(double x, int n) {
        // 1. Convert n to long to prevent overflow when n = Integer.MIN_VALUE
        long power = n;
        boolean isNegative = false;

        // 2. Track negative exponent and make power positive
        if (power < 0) {
            power = -power;
            isNegative = true;
        }

        double result = 1.0;

        // 3. Binary exponentiation loop
        while (power > 0) {
            // If power is odd, multiply the current base x into result
            if (power % 2 == 1) {
                result = result * x;
            }

            // Square the base and halve the exponent
            x = x * x;
            power = power / 2;
        }

        // 4. Invert result at the end if the exponent was originally negative
        if (isNegative) {
            result = 1.0 / result;
        }

        return result;
    }
}