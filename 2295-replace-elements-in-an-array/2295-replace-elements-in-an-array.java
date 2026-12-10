class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        int  n= nums.length;
        for(int i=0;i<n;i++){
          map.put(nums[i],i);
        }
        n= operations.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(operations[i][0])) {
                nums[map.get(operations[i][0])]=operations[i][1];
                map.put(operations[i][1],map.get(operations[i][0]));
            } 
           
        }
        
    return nums;}
}