class Solution {
    class Pair{
        int distance ;
        int index;
        Pair(int a, int b){
            this.distance = a;
            this.index = b;
        }
    }
    public int distance(int x , int y){
        int distance_calculated = ((x*x)+(y*y));
        return distance_calculated;
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            return b.distance-a.distance;
        });
        int[][] result = new int[k][2];
        for(int i=0;i<points.length;i++){
            int x = points[i][0];
            int y = points[i][1];
            int distance = distance(x,y);
            Pair heap_pair = new Pair(distance,i);
            if(pq.size()<k){
                pq.add(heap_pair);
            }
            else{
                if(heap_pair.distance<pq.peek().distance){
                    pq.poll();
                    pq.add(heap_pair);
                }
            }
        }
        for(int i=0;i<k;i++){
            result[i] = points[pq.poll().index];
        }
      
        return result;
    }
}