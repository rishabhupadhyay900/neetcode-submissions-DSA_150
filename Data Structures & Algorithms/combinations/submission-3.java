class Solution {
    int index = 0;
    
    public void rec(List<Integer> nums,List<List<Integer>> res,List<Integer> curr , int index,int k)
    {
          if(curr.size() == k){
            res.add(new ArrayList<>(curr));
            return;
          }
          if(index == nums.size()){
            return ;
          }
          

          // Take
          curr.add(nums.get(index));
          rec(nums,res,curr,index+1,k);

          curr.remove(curr.size()-1);
           // Pruning for Not Take
          if (nums.size() - (index + 1) < k - curr.size()) {
            return;
        }
          // Not Take
          rec(nums,res,curr,index+1,k);


    }   
     public List<List<Integer>> combine(int n, int k) {
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        List<Integer> nums = new ArrayList<>();
        
        for(int i =1;i<=n;i++){
            nums.add(i);
        }
        index = 0;
        rec(nums,res,curr,0,k);
        return res;
    }
}