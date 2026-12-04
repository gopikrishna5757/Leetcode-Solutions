class Solution {
    public int mySqrt(int x) {
        int low=1,high=x,ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            long prod=1L*mid*mid;
            if((prod)==x){
                return mid;
            }
            else if((prod)<x){
               ans=mid;
               low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println("asdfg");
        
    return ans;}
}