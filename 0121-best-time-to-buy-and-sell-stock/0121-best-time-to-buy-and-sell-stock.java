class Solution {
    public int maxProfit(int[] prices) {
        int minval = Integer.MAX_VALUE;
        int maxprofit = 0;
        int profit =0;
        for(int i = 0;i<prices.length;i++){
            if(minval>prices[i]){
                minval = prices[i];
            }
            else{
                profit = prices[i]-minval;
                maxprofit = Math.max(maxprofit,profit);
            }
        }
        return maxprofit;
        
    }
}