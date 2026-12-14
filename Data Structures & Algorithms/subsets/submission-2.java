class Solution {
    int index =0;

    public void rec(List<Integer>num,List<List<Integer>> res,List<Integer> curr, int index){

        if(index == num.size()){
            res.add(new ArrayList<>(curr));
            return;
        }

        // Take
       int temp = num.get(index);
       curr.add(temp);
        rec(num,res,curr,index+1);

        curr.remove(curr.size()-1);

        // Not take
        rec(num,res,curr,index+1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        List<Integer> num = new ArrayList<>();
        for(int i : nums){
            num.add(i);
        }
        index =0;
        rec(num,res,curr,0);
        return res;
    }
}
