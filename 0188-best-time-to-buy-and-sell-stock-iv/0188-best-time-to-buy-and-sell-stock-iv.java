class Solution {
    public int maxProfit(int k, int[] prices) {
        int n=prices.length;
        int[][][] dp=new int[n][2][k+1];
        for(int[][] array:dp){
            for(int[] arr:array){
                Arrays.fill(arr,-1);
            }
        } 
        int buy=1;
        return f(0,buy,k,n,prices,dp);
    }
    public int f(int i,int buy,int k,int n,int[] prices,int[][][] dp){
        if(i==n || k==0){
            return 0;
        }
        if(dp[i][buy][k]!=-1){
            return dp[i][buy][k];
        }
        if(buy==1){
            int take=-prices[i]+f(i+1,0,k,n,prices,dp);
            int nontake=f(i+1,1,k,n,prices,dp);
            dp[i][buy][k]=Math.max(take,nontake);
        }
        else{
            int take=prices[i]+f(i+1,1,k-1,n,prices,dp);
            int nontake=f(i+1,0,k,n,prices,dp);
            dp[i][buy][k]=Math.max(take,nontake);
        }
        return dp[i][buy][k];
    }
}