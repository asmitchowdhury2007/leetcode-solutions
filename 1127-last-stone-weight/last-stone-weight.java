class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.add(stones[i]);
        }
        while(!pq.isEmpty()){
            int y = pq.poll();
            if(pq.isEmpty()){
                return y;
            }
            else{
                int x = pq.poll();
                if(x!=y){
                    int difference = y-x;
                    pq.add(difference);
                }
            }
        }
        return 0;
    }
}