
class Solution {
    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if(root==null) return null;
        if(root.left!=null&&root.left.val==target&&root.left.left==null&&root.left.right==null){
            root.left=null;
        }
        if(root.right!=null&&root.right.val==target&&root.right.left==null&&root.right.right==null){
            root.right=null;
        }
        root.left=removeLeafNodes(root.left,target);
        root.right=removeLeafNodes(root.right,target);
        if(root.val==target&&root.left==null&&root.right==null) return null;
        return root;

        
    }
   
}