class Solution {
    public void rec(List<Integer> input,List<List<Integer>> res,List<Integer> op){

        int n = input.size();
        if(input.isEmpty()){
            res.add(new ArrayList<>(op));
            return;
        }

        for(int i=0;i<n;i++){
            Integer temp = input.get(i);
            input.remove(i);
            op.add(temp);

             rec(input,res,op);
            
            input.add(i,temp);
            op.remove(op.size()-1);

        }
       
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer> > res = new ArrayList<>();
        List<Integer> input = new ArrayList<>();
        List<Integer> op = new ArrayList<>();
        for (int num : nums) {
            input.add(num);
        }
        int n = nums.length;
        rec(input,res,op);
        return res;
    }
}
