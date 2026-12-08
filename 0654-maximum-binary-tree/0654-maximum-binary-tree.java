class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        // List<Integer> list = new ArrayList<>();
        // for (int i : nums) {
        // list.add(i);
        // }
        // return solve(list);

        return solve2(nums, 0, nums.length - 1);
    }

  

    public TreeNode solve2(int[] arr, int start, int end) {
        if (end < start) {
            return null;
        }
        if (start == end) {
            return new TreeNode(arr[start]);
        }
        int maxNumber = -1, maxNumberIndex = -1;
        for (int i = start; i <= end; i++) {
            if (maxNumber < arr[i]) {
                maxNumber = arr[i];
                maxNumberIndex = i;
            }
        }
        TreeNode root = new TreeNode(arr[maxNumberIndex]);
        root.left = solve2(arr, start, maxNumberIndex - 1);
        root.right = solve2(arr, maxNumberIndex + 1, end);
        return root;
    }
}