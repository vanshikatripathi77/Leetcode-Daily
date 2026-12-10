class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[][] dp=new int[n+1][n+1];  
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        return f(0,-1,n,nums,dp);
    }
    public int f(int i,int prev_idn,int n,int[] nums,int[][] dp){
        if(i==n){
            return 0;
        }
        if(dp[i][prev_idn+1]!=-1){
            return dp[i][prev_idn+1];
        }
        int nontake=f(i+1,prev_idn,n,nums,dp);
        int take=Integer.MIN_VALUE;
        if(prev_idn==-1 || nums[i]>nums[prev_idn]){
            take=1+f(i+1,i,n,nums,dp);
        }
        return dp[i][prev_idn+1]=Math.max(nontake,take);
    }
}