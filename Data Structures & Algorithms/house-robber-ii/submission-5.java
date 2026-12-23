class Solution {
     int c =0;
    public int rec(int nums[],int n,int c,int dp[][]){
        
        if(n <0){
            return 0;
        }
        if(c==1 && n ==0){
            return 0;
        }

        if(n == 0){
          return nums[0];
        }
        int a =0;
        int b =0;
          if(dp[c][n] != -1){
            return dp[c][n];
        }
        if(n == nums.length-1){
          
            a = nums[n] + rec(nums,n-2,1,dp);
            
        
            b = rec(nums,n-1,c,dp);
            return dp[c][n] = Math.max(a,b);
        }
        
        else{
          
            a = nums[n] + rec(nums,n-2,c,dp);

        
        
             b = rec(nums,n-1,c,dp);
             return dp[c][n] = Math.max(a,b);
        }

        
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[2][n+1];

       for(int i[] : dp){
         Arrays.fill(i,-1);
       }

        return rec(nums,n-1,0,dp);
    }
}
