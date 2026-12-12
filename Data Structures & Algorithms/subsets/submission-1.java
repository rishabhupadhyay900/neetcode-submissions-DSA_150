class Solution {
    int index =0;
    public void rec(List<Integer> num,List<Integer> sub,List<List<Integer>> res,int index){

        if(index == num.size()){
            res.add(new ArrayList<>(sub));
            return;
        }

        // Take 
        sub.add(num.get(index));
        rec(num,sub,res,index+1);

        // remove last elemnt from sub
        sub.remove(sub.size()-1);

        // Not take
        rec(num,sub,res,index+1);
    }
    public List<List<Integer>> subsets(int[] nums) {
     
     List<List<Integer>> res = new ArrayList<>();
     List<Integer> sub = new ArrayList<>();
     List<Integer> num = new ArrayList<>();

     for(int i : nums){
        num.add(i);
     }
     index =0;
     rec(num,sub,res,0);
      return res;
    }
}
