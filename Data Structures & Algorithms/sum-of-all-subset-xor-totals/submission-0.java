class Solution {
  int total =0;
  int ans =0;
    public void rec(int nums[],int index,int total){

        if(index == nums.length){
           ans += total;
           return;
        }
        // take
        
        rec(nums,index+1,total^nums[index]);

        // not take
        rec(nums,index+1,total);
    }

    public int subsetXORSum(int[] nums) {
        int index = 0;
        
        rec(nums,0,0);
        return ans;
    }
}