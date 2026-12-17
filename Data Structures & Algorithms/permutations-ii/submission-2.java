class Solution {
    int index =0;

    public void rec(List<Integer> in,List<Integer> out,List<List<Integer>> res){

        if(in.isEmpty()){
            res.add(new ArrayList<>(out));
            return ;
        }

        for(int i =0;i<in.size();i++){
            if( i> 0 && in.get(i).equals(in.get(i-1))) {
                continue;
                
            }
            int temp = in.remove(i);
            out.add(temp);
            
            rec(in,out,res);

            in.add(i,temp);
            out.remove(out.size()-1); // in remove we need to provide index not value
            
        }

    }
    public List<List<Integer>> permuteUnique(int[] nums) {

         Arrays.sort(nums);
         List<List<Integer>> res = new ArrayList<>();
         List<Integer> out = new ArrayList<>();
         List<Integer> in = new ArrayList<>();

         for(int i : nums){
            in.add(i);
         }

         rec(in,out,res);
         return res;
    }
}