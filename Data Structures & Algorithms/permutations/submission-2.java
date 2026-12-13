class Solution {
    int index =0;
    public void rec(List<Integer> in , List<Integer> out,int index,List<List<Integer>> res){

        if(in.isEmpty()){
            res.add(new ArrayList<>(out));
            return;
        }

        for(int i=0;i<in.size();i++){
           int temp = in.remove(i);
           out.add(temp);
           rec(in,out,index+1,res);
           in.add(i,temp);
           out.remove(out.size()-1);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> out = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        for(int i : nums){
            in.add(i);
        }
        int n = nums.length;
        if(n ==0 ){
            return res;
        }
        
        index =0;
        rec(in,out,0,res);
        return res;
    }
}
