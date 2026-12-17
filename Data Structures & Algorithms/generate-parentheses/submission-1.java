class Solution {
    public void rec(int n,int open ,int close,List<String> res,String curr){

        if(open == n && close == n){
            res.add(curr);
            return;
        }
        
        
        // take open
        if(open < n ){
         
        rec(n,open+1,close,res,curr + "(" );
        }
        // Take close
        if(open > close){
        
            rec(n,open,close+1,res,curr + ")");
    }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        int open  =0;
        int close =0;
        String curr = "";
        rec(n,open,close,res,curr);
        return res;
    }
}
