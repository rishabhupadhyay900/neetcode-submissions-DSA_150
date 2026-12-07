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

    public int bfs(TreeNode root,int max){

        if(root == null){
            return 0;
        }

       int lh =  bfs(root.left,max);
       int rh = bfs(root.right,max);
       
        return 1+ Math.max(lh,rh);
    }
    
    public int maxDepth(TreeNode root) {
       
       int max =0;

      return bfs(root,0);
    }
}
