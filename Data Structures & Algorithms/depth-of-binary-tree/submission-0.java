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
    
    
    public int inorder(TreeNode root,int depth){

        if(root == null){
            return 0;
        }

       int lh = inorder(root.left,depth);
       int rh = inorder(root.right,depth);
 
       return 1 + Math.max(lh,rh);      
    }
    public int maxDepth(TreeNode root) {
       
    return inorder(root,0);
    
    }
}
