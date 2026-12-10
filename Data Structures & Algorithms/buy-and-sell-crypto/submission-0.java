class Solution {
    public int maxProfit(int[] prices) {
        int i=0;
        int j = 1;
        int maxprofit =0;
        while(j<prices.length){
            if(prices[i]<prices[j]){
                int profit = prices[j]- prices[i];
                if(profit>maxprofit){
                    maxprofit=profit;
                }
            } else{
                i=j;
            }
            j++;
        }
        return maxprofit;
    }
}
