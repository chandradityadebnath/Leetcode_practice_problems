class Solution {
    public int maxProfit(int[] prices) {
        // Track the lowest price seen so far
        int minPrice = Integer.MAX_VALUE;
        // Track the maximum profit achieved
        int maxProfit = 0;
        
        for (int price : prices) {
            if (price < minPrice) {
                // Found a cheaper day to buy
                minPrice = price;
            } else if (price - minPrice > maxProfit) {
                // Found a better day to sell, update max profit
                maxProfit = price - minPrice;
            }
        }
        
        return maxProfit;
    }
}
