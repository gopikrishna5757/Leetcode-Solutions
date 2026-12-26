class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] a= new boolean[101];
        for(int l:bulbs){
            if(!a[l]){
                a[l]=true;
            }
            else{
                a[l]=false;
            }
        }
        int c=0;
        for(boolean i:a){
            if(i){
              c++;
            }
        }
        bulbs.clear();
        for(int i=1;i<101;i++){
            if(a[i]) bulbs.add(i);
        }

        
    return bulbs;}
}