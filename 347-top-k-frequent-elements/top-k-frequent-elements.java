class Solution {
    class Pair{
        int frequency;
        int value;
        Pair(int freq, int val){
            frequency = freq;
            value = val;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        int result[] = new int[k];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) ->{
            if(a.frequency != b.frequency){
                return a.frequency-b.frequency;
            }
            return a.value-b.value;
        });
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int key : map.keySet()){
            int value = key;
            int frequency = map.get(key);
            Pair curr = new Pair(frequency,value);
            if(pq.size()<k){
                pq.add(curr);
            }
            else{
                if(curr.frequency>pq.peek().frequency){
                    pq.poll();
                    pq.add(curr);
                }

            }
        }
        for(int i=0;i<k;i++){
            result[i]=pq.poll().value;
        }
        return result;
    }
}