class Solution {
    
    int count =0;
    public void rec(String s , int l ,int r,int dpp[][],Boolean dp[][] ){

        if(l > r){
            return ;
        }
       if(dpp[l][r] != -1){
        return ;
       }

       dpp[l][r] = 1;
      
        if(isPalindrome(s,l,r,dp)){
            count++;
        }

        // remove left 
        rec(s,l+1,r,dpp,dp);

        // remove right
        rec(s,l,r-1,dpp,dp);

       
    }
    public Boolean isPalindrome(String s , int l , int r,Boolean dp[][]){

        if(l >= r){
            return true;
        }
       if(dp[l][r] != null){
        return dp[l][r];
       }
        if(s.charAt(l) != s.charAt(r)){
            return false;
        }
       return dp[l][r] = isPalindrome(s,l+1,r-1,dp);

    }
    public int countSubstrings(String s) {
        int n = s.length();
        int dpp[][] = new int[n][n];
        for(int i[] : dpp)
        Arrays.fill(i,-1);
        Boolean dp[][] = new Boolean[n][n];
        rec(s,0,n-1,dpp,dp);
        return count;
    }
}
