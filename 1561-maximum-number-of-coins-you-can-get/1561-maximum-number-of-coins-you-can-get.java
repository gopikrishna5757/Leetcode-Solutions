class Solution {
    public int maxCoins(int[] piles) {
        PriorityQueue<Integer> pq= new PriorityQueue<>((a,b)->{
            return Integer.compare(b,a);
        });
        for(int i:piles){
            pq.add(i);
        }
        int c=0,sum=0,n=piles.length;
        while(true){
            pq.poll();
            sum+=pq.poll();
            c++;
            if(c==n/3) return sum;
        }
    }
}

