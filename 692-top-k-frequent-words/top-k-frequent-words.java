class Solution {
    class Pair{
        int frequency;
        String value;
        Pair(int freq, String val){
            frequency = freq;
            value = val;
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        List<String> result = new ArrayList<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(a.frequency != b.frequency){
                return a.frequency-b.frequency;
            }
            return b.value.compareTo(a.value);
        });
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<words.length;i++){
            map.put(words[i],map.getOrDefault(words[i],0)+1);
        }
        for(String key : map.keySet()){
            String value = key;
            int freq = map.get(key);
            Pair curr = new Pair(freq,value);
            if(pq.size()<k){
                pq.add(curr);
            }
            else{
                if(curr.frequency>pq.peek().frequency){
                    pq.poll();
                    pq.add(curr);
                }
                else if(curr.frequency==pq.peek().frequency){
                    if(curr.value.compareTo(pq.peek().value)<0){
                        pq.poll();
                        pq.add(curr);
                    }
                }
                else{
                    continue;
                }
            }
        }
        for(int i=0;i<k;i++){
            result.add(pq.poll().value);
        }
       
        Collections.reverse(result);
        
        return result;
    }
}