class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE,max2=Integer.MIN_VALUE,min1=Integer.MAX_VALUE,min2=Integer.MAX_VALUE;
        for(int i:nums){
            if(i>max1){
                max2=max1;
                max1=i;
            }
            else if(i>max2){
                max2=i;
            }
            if(i<min1){
                min2=min1;
                min1=i;
            }
            else if(i<min2){
                min2=i;
            }
        }
        long ans = 1L*(-100000)*min1*max1;
        ans=Math.max(ans,1L*(-100000)*min1*min2);
        ans=Math.max(ans,1L*(100000)*min1*min2);
        ans=Math.max(ans,1L*(100000)*min1*max1);
        ans=Math.max(ans,1L*(-100000)*max1*max2);
        ans=Math.max(ans,1L*(100000)*max1*max2);
        return ans;}
        
}