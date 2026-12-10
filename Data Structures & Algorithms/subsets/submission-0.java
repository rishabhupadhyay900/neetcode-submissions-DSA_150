class Solution {
    int index =0;

    public void rec(int nums[],List<List<Integer>> res,int index,List<Integer> curr){

        if(index == nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }

        // Take
        curr.add(nums[index]);
        rec(nums,res,index+1,curr);
        curr.remove(curr.size()-1);

        // Not Take
        rec(nums,res,index+1,curr);
    }
    public List<List<Integer>> subsets(int[] nums) {
         
      List<List<Integer>> res = new ArrayList<>();
      index = 0;
      List<Integer> curr = new ArrayList<>();
      rec(nums,res,0,curr); 
         
         return res;
    }
}
