class Solution {
    public int[][] sortMatrix(int[][] grid) {
        int n= grid.length,m=grid[0].length;
        List<Integer> l= new ArrayList<>();
        for(int j=m-1;j>=1;j--){
            int k=0;
            for(int i=j;i<m;i++){
               l.add(grid[k++][i]); 
            }
            Collections.sort(l);
            k=0;
            System.out.print(l);
            for(int i=j;i<m;i++){
               grid[k][i]=l.get(k++);
            }
            l.clear();    
        }
        for(int j=0;j<n;j++){
            int k=0;
            for(int i=j;i<n;i++){
               l.add(grid[i][k++]); 
            }
            Collections.sort(l,Collections.reverseOrder());
            k=0;
            System.out.print(l);
            for(int i=j;i<m;i++){
              grid[i][k]=l.get(k++);
            }
            l.clear();    
        }
        
   return grid; }
}