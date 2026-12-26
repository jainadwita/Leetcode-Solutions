class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length-1;
        int right = n;
        int profit = 0;
        for(int mid = n; mid>=0; mid--){
            if(prices[mid]>prices[right]){
                right = mid;
            }
            else{
                if(prices[right]-prices[mid]>profit){
                    profit = prices[right]-prices[mid];
                }
            }
        }
        return profit;
    }
}