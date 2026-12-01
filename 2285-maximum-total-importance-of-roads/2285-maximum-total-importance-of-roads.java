class Solution {
    public long maximumImportance(int n, int[][] roads) {
        int[] freq= new int[n];
        PriorityQueue<Integer> pq= new PriorityQueue<>((a,b)->{
            return Integer.compare(freq[b],freq[a]);
        });
        int size= roads.length;
        long sum=0;
        for(int i=0;i<size;i++){
            freq[roads[i][0]]++;
            freq[roads[i][1]]++;
        }
        for(int i=0;i<n;i++){
            pq.add(i);
        }
        int c=n;
        while(!pq.isEmpty()){
            freq[pq.poll()]=c--;
        }
        System.out.println();
        for(int[] i:roads){
            sum+=freq[i[0]]+freq[i[1]];
        }


        
    return sum;}
}