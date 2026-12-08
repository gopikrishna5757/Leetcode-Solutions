class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        int n = nums.length, max = 0;
        int[] a = new int[201];
        for (int i = 0; i < n; i++) {
            a[nums[i]]++;
            max = Math.max(max, a[nums[i]]);
        }
        List<List<Integer>> ll = new ArrayList<>();
        while(max-->0){
            ll.add(new ArrayList<>());
        }
        for (int i = 0; i < 201; i++) {
            int c=0;    
            while (a[i]-- > 0) {
                ll.get(c++).add(i);
            }

        }

    return ll;}
}