class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        int[][] dp=new int[n][2];
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        int buy=1;
        return f(0,buy,n,prices,dp,fee);
    }
    public int f(int i,int buy,int n,int[] prices,int[][] dp,int fee){
        if(i==n){
            return 0;
        }
        if(dp[i][buy]!=-1){
            return dp[i][buy];
        }
        if(buy==1){
            int take=-prices[i]+f(i+1,0,n,prices,dp,fee);
            int nontake=f(i+1,1,n,prices,dp,fee);
            dp[i][buy]=Math.max(take,nontake);
        }
        else{
            int take=prices[i]-fee+f(i+1,1,n,prices,dp,fee);
            int nontake=f(i+1,0,n,prices,dp,fee);
            dp[i][buy]=Math.max(take,nontake);
        }
        return dp[i][buy];
    }
}