class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int buying = prices[0]; 
        int profit = 0; 

        for (int day = 1; day < n; day++) { 
            int selling = prices[day]; 

            buying = Math.min(buying, prices[day]); 
            profit = Math.max(profit, selling - buying); 
        }

        return profit;
    }
}