class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] a= new int[101];
        for(int l:bulbs){
            if(a[l]==0){
                a[l]=1;
            }
            else{
                a[l]=0;
            }
        }
        int c=0;
        for(int i:a){
            if(i==1){
              c++;
            }
        }
        bulbs.clear();
        for(int i=1;i<101;i++){
            if(a[i]==1) bulbs.add(i);
        }

        
    return bulbs;}
}