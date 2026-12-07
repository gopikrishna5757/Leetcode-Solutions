class Solution {
    public int minimumBuckets(String s) {
        int n= s.length();
        int i=0,ans=0;
        //boolean[] a= new boolean[n];
        while(i<n){
            if(s.charAt(i)=='.'){
                i++;
                 continue;
            }
            else if((i<n-1)&&(s.charAt(i+1)=='.')){
                ans++;
                i+=2;
            }
            else if(i>=1&&s.charAt(i-1)=='.'){
                ans++;    
            }
            else{
               return -1;
            } 
            i++;
        }
        
    return ans;}
}