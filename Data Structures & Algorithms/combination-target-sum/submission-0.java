class Solution {
  int index =0;
  int sum =0;
  public void rec(List<Integer> num,List<Integer> sub,List<List<Integer>> res,int index,int sum,int target){
   
   if(index == num.size()){
    return;
   }
   if(sum > target){
    
    return;
   }
   if(sum == target){
    res.add(new ArrayList<>(sub));
    return;
   }

   // take
   sub.add(num.get(index));
   sum += num.get(index);
   rec(num,sub,res,index,sum,target);

   // removing last element from sum and sub
   sum -= sub.remove(sub.size()-1);

   // Not Take
   rec(num,sub,res,index+1,sum,target);

  }

public List<List<Integer>> combinationSum(int[] nums, int target)  {
         
         List<List<Integer>> res = new ArrayList<>();
         List<Integer > sub  = new ArrayList<>();
         List<Integer> num = new ArrayList<>();
         for(int i: nums){
            num.add(i);
         }
         sum =0;
         index =0;
         rec(num,sub,res,0,0,target);
    return res;
    }
}
