class Solution {
    int index =0;

    public void rec(List<Integer> num,List<List<Integer>> res,List<Integer> curr,int index){
   
       if(index == num.size()){
        res.add(new ArrayList<>(curr));
        return;
       }

       //Take
       curr.add(num.get(index));
       rec(num,res,curr,index+1);

       curr.remove(curr.size()-1);

       // Not Take
       while(index +1 < num.size() && num.get(index).equals(num.get(index+1))){
        index++;
       }
       rec(num,res,curr,index+1);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        List<Integer> num = new ArrayList<>();
        for(int i : nums){
            num.add(i);
        }
        rec(num,res,curr,0);
        
        return res;
    }
}
