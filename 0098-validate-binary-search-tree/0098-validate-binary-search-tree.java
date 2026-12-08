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
    private int getMax(TreeNode root){
        int max=root.val;
        if(root.left!=null){
            max=Math.max(max,getMax(root.left));
        }
        if(root.right!=null){
            max=Math.max(max,getMax(root.right));
        }
        return max;
    }

    private int getMin(TreeNode root){
        int min=root.val;
        if(root.left!=null){
            min=Math.min(min,getMin(root.left));
        }
        if(root.right!=null){
            min=Math.min(min,getMin(root.right));
        }
        return min;
    }
    public boolean isValidBST(TreeNode root) {

        if(root==null){
            return true;
        }

        if(root.left!=null && getMax(root.left)>=root.val){
            return false;
            
        }

        if(root.right!=null && getMin(root.right)<=root.val){
            return false;
            
        }

        return isValidBST(root.left) && isValidBST(root.right);
        
    }
}