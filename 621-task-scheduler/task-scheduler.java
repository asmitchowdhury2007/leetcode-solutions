class Solution {
    class Pair{
        int frequency;
        char value;
        Pair(int freq, char val){
            this.frequency = freq;
            this.value = val;
        }
    }
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            return b.frequency-a.frequency;
        });
        int seat = 1;
        HashMap<Character,Integer> frequency = new HashMap<>();
        HashMap<Character,Integer> free = new HashMap<>();
        for(int i=0;i<tasks.length;i++){
            frequency.put(tasks[i],frequency.getOrDefault(tasks[i],0)+1);
            free.put(tasks[i],1);
        }
        for(char key : frequency.keySet()){
            Pair newPair = new Pair(frequency.get(key),key);
            pq.add(newPair);
        }
        while(!pq.isEmpty()){
            ArrayList<Pair> pulled = new ArrayList<>();
            while(!pq.isEmpty()){
                Pair top = pq.peek();
                int freq = top.frequency;
                char value = top.value;
                pq.poll();
                if(free.get(value)<=seat){
                    if(--freq>0){
                        pq.add(new Pair(freq,value));
                        free.put(value,seat+n+1);
                    }
                    break;
                }
                else{
                    pulled.add(top);
                }
            }
            for(int i=0;i<pulled.size();i++){
                pq.add(pulled.get(i));
            }
            seat++;
        }
        return seat-1;
    }
}