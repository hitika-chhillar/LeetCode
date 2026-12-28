// Last updated: 12/28/2026, 7:00:31 PM

class Solution {
    public List<String> topKFrequent(String[] words, int k) {

        // Step 1: Count frequency
        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        // Step 2: Create Min Heap
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {

            if (map.get(a).equals(map.get(b))) {
                return b.compareTo(a);
            }

            return map.get(a) - map.get(b);
        });

        // Step 3: Add words into heap
        for (String word : map.keySet()) {

            pq.add(word);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Step 4: Store answer
        List<String> res = new ArrayList<>();

        while (!pq.isEmpty()) {
            res.add(pq.poll());
        }

        // Step 5: Reverse the result
        Collections.reverse(res);

        return res;
    }
}
