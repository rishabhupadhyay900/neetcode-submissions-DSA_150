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
     Queue<Pair<TreeNode,Integer> > q = new LinkedList<>();
     q.offer(new Pair<>(root,1));
     int max =0;
     while(!q.isEmpty()){
      Pair<TreeNode,Integer> curr = q.poll();
      TreeNode node = curr.getKey();
      int depth = curr.getValue();
      
      max = Math.max(max,depth);
      if(node.left != null){
       q.offer(new Pair<>(node.left,depth+1));
      }
      if(node.right != null){
        q.offer(new Pair<>(node.right,depth+1));
      }

     }
     return max;
    }
}
