class Solution {

    public void rec(List<Integer> input ,List<Integer> output,List<List<Integer>> res){

        if(input.isEmpty()){
            res.add(new ArrayList<>(output));
            return;
        }

        for(int i=0;i<input.size();i++){
            int temp = input.remove(i);
            output.add(temp);
            rec(input,output,res);
            input.add(i,temp);
            output.remove(output.size()-1);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
         List<List<Integer>> res = new ArrayList<>();
         List<Integer> input = new ArrayList<>();
         List<Integer> output = new ArrayList<>();

         for(int i : nums){
          input.add(i);
         }

         rec(input,output,res);
         return res;
    }
}
