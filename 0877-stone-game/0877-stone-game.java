class Solution {
    private Integer[][] dp;
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        dp = new Integer[n][n];
        return solve(piles,0,n-1) > 0;
        
    }
    private int solve(int[] piles,int i,int j){
        if(i==j){
            return piles[i];
        }

        if(dp[i][j] != null){
            return dp[i][j];
        }
        int pickleft = piles[i] -solve(piles,i+1,j);
        int pickright= piles[j] -solve(piles,i,j-1);
        dp[i][j]=Math.max(pickleft,pickright);
        return dp[i][j];
    }
}