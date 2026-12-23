class Solution {
    int index =0;
    int c =0;
    public int rec(int cost[],int n,int index,int dp[]){

        if(index ==0 || index ==1){
            
            return 0;
        }
         
         if(dp[n] != -1){
            return dp[n];
         }
           int a = cost[index -1] + rec(cost,n-1,index-1,dp);
        
        
        
            int b = cost[index -2] + rec(cost,n-2,index-2,dp);
        
        return dp[n] = Math.min(a,b);

    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n+1];
    
            Arrays.fill(dp,-1);
        
       return rec(cost,n,n,dp);
    }
}
