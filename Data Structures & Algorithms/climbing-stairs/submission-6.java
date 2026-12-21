class Solution {
   // int index =0;

    public int rec(int n,int dp[]){
        if(n ==0){
            return 1; 
        }
         
         if(dp[n] != -1){
            return dp[n];
         }
        // take 
        int take =0;
        if(n >0){
            take = rec(n-1,dp);
        }
        int ntake =0;
        if(n >= 2){
           ntake = rec(n-2,dp);
        }
        return dp[n] = take + ntake;
    }
    public int climbStairs(int n) {
        int dp[] = new int[n+1];
        for (int i = 0; i < dp.length; i++) {
    dp[i] = -1;
}
        return rec(n,dp);
    }
}
