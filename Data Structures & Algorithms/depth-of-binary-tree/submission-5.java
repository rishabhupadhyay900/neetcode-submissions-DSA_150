/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    
    public int maxDepth(TreeNode root) {
      
      if(root == null){
        return 0;
      } 
      Stack<Pair<TreeNode,Integer>> s = new Stack<>();
      int max =0;
      s.push(new Pair<>(root,1));

      while(!s.isEmpty()){
        Pair<TreeNode,Integer> curr = s.pop();
        
        TreeNode node = curr.getKey();
        int depth = curr.getValue();
        max = Math.max(max,depth);
        if(node.right != null){
            s.push(new Pair<>(node.right,depth+1)); 
          }
        if(node.left != null){
        s.push(new Pair<>(node.left,depth+1));
        }  

        }

        
      return max;
    }
}
