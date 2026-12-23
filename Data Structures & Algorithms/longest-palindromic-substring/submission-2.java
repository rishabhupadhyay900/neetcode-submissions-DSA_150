class Solution {

    public String rec(String s ,int l,int r,String dp[][]){

        if(l > r){
            return "";
        }
         
        if(dp[l][r] != null){
            return dp[l][r];
        }
        if(isPal(s,l,r)){
            return dp[l][r] = s.substring(l,r+1);
        }

        // remove LeftMost

        String a = rec(s,l+1,r,dp);

        // remove RightMost
        String b = rec(s,l,r-1,dp);

        return dp[l][r] = (a.length() > b.length()) ? a:b;

    }

    public boolean isPal(String s ,int l ,int r){

        if(l > r){
            return true;
        }
        if(s.charAt(l) != s.charAt(r)){
            return false;
        }

        return isPal(s,l+1,r-1);
    }
    public String longestPalindrome(String s) {
        String dp[][] = new String[s.length()][s.length()];
       
        String ans = rec(s,0,s.length()-1,dp);
        
        return ans;
    }
}
