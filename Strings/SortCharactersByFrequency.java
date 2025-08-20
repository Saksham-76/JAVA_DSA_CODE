import java.util.*;

public class SortCharactersByFrequency {
    public static String frequencySort(String s){
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for(char c: s.toCharArray()){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        pq.addAll(freqMap.entrySet());

        StringBuilder sb = new StringBuilder();
        while(!pq.isEmpty()){
            Map.Entry<Character, Integer> entry = pq.poll();
            char ch = entry.getKey();
            int count = entry.getValue();
            for(int i=0; i<count; i++){
                sb.append(ch);
            }
        }

        return sb.toString();
    }
    public static void main(String[] args) {
        
    }
}
