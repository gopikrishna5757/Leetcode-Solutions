class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ll= new ArrayList<>();
       
        int  n = land.length,m = land[0].length,c=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    int p1=i,p2=j;
                    int[] a= new int[4];
                    a[0]=p1;
                    a[1]=p2;
                    land[i][j]=0;
                    while(p1<n-1&&land[p1+1][p2]==1){
                        
                        p1++;
                    }
                    while(p2<m-1&&land[p1][p2+1]==1){
                        
                        p2++;
                    }
                    a[2]=p1;
                    a[3]=p2;
                   ll.add(a);
                   c++;
                   for(int k=a[0];k<=a[2];k++){
                    for(int l=a[1];l<=a[3];l++){
                        land[k][l]=0;
                    }
                   }
                } 
            }
        }
        int k=0;
        int[][] res= new int[c][4];
        for(int[] ans:ll){
            res[k++]=ans;
        }
        
    return res;}
}