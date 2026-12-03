class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            // Best buy price seen strictly before or on the current day
            if (price < minPrice) {
                minPrice = price;
            } else {
                // Potential profit if selling today after buying at minPrice
                int profit = price - minPrice;
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }

        return maxProfit;
    }
}