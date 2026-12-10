class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        int  n= nums.length;
        for(int i=0;i<n;i++){
          map.put(nums[i],i);
        }
        n= operations.length;
        for(int i=0;i<n;i++){
            int ind=map.get(operations[i][0]);
            nums[ind]=operations[i][1];
            map.remove(operations[i][0]);
            map.put(operations[i][1],ind);     
        }
        
    return nums;}
}