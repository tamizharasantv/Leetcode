import java.util.HashMap;
import java.util.PriorityQueue;

class Solution {
    public String frequencySort(String s) {

        // Step 1: Count each character
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Step 2: Sort characters by frequency
        PriorityQueue<Character> pq =
            new PriorityQueue<>((a, b) ->
                Integer.compare(map.get(b), map.get(a))
            );

        for (char c : map.keySet()) {
            pq.offer(c);
        }

        // Step 3: Build the result
        StringBuilder result = new StringBuilder();

        while (!pq.isEmpty()) {
            char c = pq.poll();
            int frequency = map.get(c);

            for (int i = 0; i < frequency; i++) {
                result.append(c);
            }
        }

        return result.toString();
    }
}
