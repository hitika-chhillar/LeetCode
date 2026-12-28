// Last updated: 12/28/2026, 7:00:13 PM
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

       int n = nums.length;

        // Step 1: Count frequency
       HashMap<Integer,Integer> f = new HashMap<>();
       for(int i =0; i< n; i++){
        f.put(nums[i], f.getOrDefault(nums[i], 0) + 1);
       }

         // Step 2: Create Min Heap
         PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> a[0] - b[0]
         );

          // Step 3: Traverse HashMap
          for(Map.Entry<Integer,Integer> entry: f.entrySet()){

            int element = entry.getKey();
            int freq = entry.getValue();

            int[] curr = {freq, element}; //freq[0], element[1]

             if (pq.size() < k) { //kuch add nhi h
                pq.add(curr);
                continue;
            }

            if (freq > pq.peek()[0]) { //peek freq choti h 
                pq.poll();
                pq.add(curr);
            }
        }

        // Step 4: Store answer
        int[] res = new int[k]; //result bnaya
        int index = 0; //index badhega ek ek krke

        while (!pq.isEmpty()) { //map khali krenge
            res[index++] = pq.poll()[1]; //poll[1] mtlb element nikalenge sirf
        }

        return res;
    }
}