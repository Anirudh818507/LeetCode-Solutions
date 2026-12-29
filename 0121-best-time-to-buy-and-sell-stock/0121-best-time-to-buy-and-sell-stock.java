class Solution {
    public int maxProfit(int[] prices) {
        int result = 0;
        int mini = prices[0];
        int n = prices.length;
        for(int i=1;i<n;i++)
        {
            int cost = prices[i]-mini;
            result = Math.max(cost,result);
            mini = Math.min(mini,prices[i]);
        }
        return result;
    }
}