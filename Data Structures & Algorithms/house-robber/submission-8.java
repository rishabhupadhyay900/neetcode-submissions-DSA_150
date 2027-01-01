class Solution {
     
     int rec(int nums[],int n,int dp[]){
        if(n < 0){
            return 0;
        }
        if(n ==0){
            return nums[0];
        }
        
       if(dp[n] != -1){
        return dp[n];
       }
        // take 
        int a = nums[n] + rec(nums,n-2,dp);

        // Not take
        int b = rec(nums,n-1,dp);
       return dp[n] = Math.max(a,b);
     }
    
    public int rob(int[] nums) {
        int n = nums.length;
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
       return rec(nums,n-1,dp);
    }
}
