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
    int sum;

    Solution() {
        sum = 0;
    }

    public int sumEvenGrandparent(TreeNode root) {
        if (root == null)
            return 0;
        if ((root.val) % 2 == 0) {
            sum += findans(root.left, root.right);
        }
        sumEvenGrandparent(root.left);
        sumEvenGrandparent(root.right);
        return sum;

    }

    public static int findans(TreeNode left, TreeNode right) {
        int sum = 0;
        if (left != null) {
            if (left.left != null)
                sum += left.left.val;
            if (left.right != null)
                sum += left.right.val;
        }
        if (right != null) {
            if (right.left != null)
                sum += right.left.val;
            if (right.right != null)
                sum += right.right.val;
        }

        return sum;
    }
}