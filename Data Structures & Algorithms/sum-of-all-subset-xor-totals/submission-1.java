class Solution {
    int total =0;
    int index =0;
    int temp =0;
    public void rec(List<Integer> num,int index,int temp){

        if(index == num.size()){
            total += temp;
            return;
        }
        // Take
        rec(num,index+1,temp^num.get(index));

        // Not Take
        rec(num,index+1,temp);
    }
    public int subsetXORSum(int[] nums) {
        
        List<Integer> num = new ArrayList<>();
        for(int i : nums){
            num.add(i);
        }
      //  List<Integer> temp = new ArrayList<>();
        rec(num,0,0);
        return total;
    }
}