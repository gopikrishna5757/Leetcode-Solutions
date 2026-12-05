class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb= new StringBuilder(s);
        int i=0,j=1;
        while(j<n){
            int l1=sb.charAt(i);
            int l2=sb.charAt(j);
            if(Math.abs(l1-l2)==1||Math.abs(l1-l2)==25){
                sb.delete(i,j+1);
                n-=2;
                if(i!=0){
                    i--;
                    j--;
                }
               
            }
            else{
                i++;
                j++;
            }
        }
        
    return sb.toString();}
}