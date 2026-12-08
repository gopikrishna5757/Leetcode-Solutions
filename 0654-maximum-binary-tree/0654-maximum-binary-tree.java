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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        int  n= nums.length;
        return construct(nums,0,n-1,n);

        
    }
    public static TreeNode construct(int[] nums,int left,int right,int n){
        if(left>right) return null;
        if(right==left) return new TreeNode(nums[left]);
        int max=nums[left],ind=left;
        for(int i=left+1;i<=right;i++){
            if(nums[i]>max){
                max= nums[i];
                ind = i;
            }
        }
        TreeNode root= new TreeNode(max);
        root.left=construct(nums,left,ind-1,n);
        root.right=construct(nums,ind+1,right,n);
        return root;
    }
}