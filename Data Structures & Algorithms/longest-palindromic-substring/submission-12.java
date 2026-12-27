class Solution {

    public String rec(String s ,int l,int r,String dp[][],Boolean paldp[][]){

        if(l > r){
            return "";
        }
         
        if(dp[l][r] != null){
            return dp[l][r];
        }
        
        if(isPal(s,l,r,paldp)){
            return dp[l][r] = s.substring(l,r+1);
        }

        // remove LeftMost

        String a = rec(s,l+1,r,dp,paldp);

        // remove RightMost
        String b = rec(s,l,r-1,dp,paldp);

        return dp[l][r] = (a.length() > b.length()) ? a:b;

    }

    public boolean isPal(String s ,int l ,int r,Boolean paldp[][]){

        if(l > r){
            return true;
        }
        if(paldp[l][r] != null){
            return paldp[l][r];
        }
        if(s.charAt(l) != s.charAt(r)){
            return paldp[l][r] = false;
        }

        return paldp[l][r] = isPal(s,l+1,r-1,paldp);
    }
    public String longestPalindrome(String s) {
        String dp[][] = new String[s.length()][s.length()];
        Boolean paldp[][] = new Boolean[s.length()][s.length()];
        String ans = rec(s,0,s.length()-1,dp,paldp);
        
        return ans;
    }
}
