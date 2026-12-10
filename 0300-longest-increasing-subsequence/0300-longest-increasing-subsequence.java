class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[][] dp=new int[n+1][n+1];
        for(int[] arr:dp){
            Arrays.fill(arr,0);
        }
        for(int i=n-1;i>=0;i--){
            for(int prev_idx=i-1;prev_idx>=-1;prev_idx--){
                int nontake=dp[i+1][prev_idx+1];
                int take=Integer.MIN_VALUE;
                if(prev_idx==-1 || nums[i]>nums[prev_idx]){
                    take=1+dp[i+1][i+1];
                }
                dp[i][prev_idx+1]=Math.max(take,nontake);
            }
        }
        return dp[0][0];
    }
}