class Solution {
    class Pair{
        int capital;
        int profit;
        Pair(int capital, int profit){
            this.capital = capital;
            this.profit = profit;
        }
    }
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        Pair[] projects = new Pair[profits.length];
        for(int i=0;i<profits.length;i++){
            Pair current = new Pair(capital[i],profits[i]);
            projects[i] = current;
        }
        Arrays.sort(projects,(a,b)-> a.capital-b.capital);
        int idx = 0;
        while(k>0){
            while(idx<projects.length){
                if(projects[idx].capital>w){
                    break;
                }
                pq.add(projects[idx].profit);
                idx++;
            }
            if(pq.isEmpty()){
                return w;
            }
            w = w + pq.peek();
            pq.poll();
            k--;
        }
        return w;
    }
}