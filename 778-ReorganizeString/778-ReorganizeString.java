// Last updated: 12/29/2026, 10:32:26 PM
class Solution {
    public String reorganizeString(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Max Heap: character with highest frequency comes first
        PriorityQueue<Character> pq = new PriorityQueue<>((a, b) ->
            map.get(b) - map.get(a)
        );

        for (char ch : map.keySet()) {
            pq.add(ch);
        }

        StringBuilder ans = new StringBuilder();

        while (pq.size() > 1) { //jab tk 1 se zada char h loop chalao.

            char first = pq.poll(); //ek ek char nikala map se
            char second = pq.poll();

            ans.append(first); //ans array m add kro
            ans.append(second);
 
            map.put(first, map.get(first) - 1); //ek ek freq decrease kro
            map.put(second, map.get(second) - 1);


             //Check kar rahe hain ki a ki frequency abhi bhi bachi hai ya nahi.   
            if (map.get(first) > 0) {
                pq.add(first); //a ko dubara heap m add krenge
            }

            if (map.get(second) > 0) {
                pq.add(second);
            }
        }

        // Handle the last remaining character
        if (!pq.isEmpty()) {
            char last = pq.poll(); //last char nikalange

            if (map.get(last) > 1) { //agr last same char 1 se zada h 
                return "";
            }

            ans.append(last);
        }

        return ans.toString();
    }
}

    