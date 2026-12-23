class Solution {
    public int rec(int n,int dp[]){

        if(n == 0){
            return 0;
        }
        if(n==1 || n == 2){
            return 1;
        }
       
       if(dp[n] != -1){
        return dp[n];
       }
       int a =0;
       if(n >0)
        a= rec(n-1,dp);
       
       int b =0;
        if(n >1)
        b = rec(n-2,dp);
        
        int c =0;
        if(n>2)
        c = rec(n-3,dp);

        return dp[n] = a+b+c;
    }
    public int tribonacci(int n) {
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        return rec(n,dp);
    }
}