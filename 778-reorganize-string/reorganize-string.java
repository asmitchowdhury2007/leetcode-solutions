class Solution {
    class Pair{
        int frequency;
        char element;
        Pair(int freq, char value){
            this.frequency = freq;
            this.element = value;
        }
    }
    public String reorganizeString(String s) {
        char[] result = new char[s.length()];
        int seat = 0;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(a.frequency!=b.frequency){
                return b.frequency-a.frequency;
            }
            return b.element-a.element;
        });
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        for(char key : map.keySet()){
            Pair pair = new Pair(map.get(key),key);
            pq.add(pair);

        }
        while(!pq.isEmpty()){
            Pair removed = pq.poll();
            if(seat==0 || result[seat-1]!=removed.element){
                result[seat] = removed.element;
                seat++;
                removed.frequency--;
                if(removed.frequency>0){
                    pq.add(removed);
                }
            }
            else{
                if(pq.isEmpty()){
                    return "";
                }
                else{
                    Pair second_delete = pq.poll();
                    result[seat]  = second_delete.element;
                    seat++;
                    pq.add(removed);
                    second_delete.frequency--;
                    if(second_delete.frequency>0){
                        pq.add(second_delete);
                    }
     
                }
            }
        }
        return new String (result);
    }
}