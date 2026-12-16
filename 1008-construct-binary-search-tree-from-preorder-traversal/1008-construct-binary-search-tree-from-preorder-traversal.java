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
    public static TreeNode construct(int val,TreeNode root){
        if(root==null){
            return new TreeNode(val);
        }
        if(root.val<val){
            root.right=construct(val,root.right);
            return root;
        }
        else{
            root.left=construct(val,root.left);
            return root;
        }
        


    }
    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root=null;
        for(int i:preorder){
            root=construct(i,root);
        }
        return root;
        
    }
}