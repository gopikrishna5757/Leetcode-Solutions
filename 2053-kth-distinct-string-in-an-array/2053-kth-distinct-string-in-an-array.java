class Solution {
    public String kthDistinct(String[] arr, int k) {
      Set<String> s1= new HashSet<>();
      Set<String> s2= new HashSet<>();
      for(String s:arr){
          if(s1.contains(s)){
            s1.remove(s);
            s2.add(s);
          }
          else if(!s2.contains(s)){
            s1.add(s);
          }
      }
      for(String s:arr){
        if(s1.contains(s)){
            if(k==1) return s;
            else k--;
            
        }
      }




        
        
    return "";}
}