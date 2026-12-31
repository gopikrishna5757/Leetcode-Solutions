class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        Set<Integer> s= new HashSet<>();
        for(int i=0;i<n;i++){
            int p1=edges[i][0];
            int p2=edges[i][1];
            
            if(s.contains(p1)){
                 return p1;
            }
            else{
                  s.add(p1);
            }
            if(s.contains(p2)){
                 return p2;
            }
            else{
                  s.add(p2);
            }
           
        }
        
    return 0;}
}