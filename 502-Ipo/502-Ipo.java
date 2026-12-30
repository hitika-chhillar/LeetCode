// Last updated: 12/30/2026, 11:39:58 PM
class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

          // Min Heap: minimum required capital ke liye
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(capital[a], capital[b])
        );

        // Max Heap: maximum profit ke liye.
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(profits[b], profits[a])
        );

         // Add all project indexes to Min Heap
         for(int i=0; i<capital.length; i++){
            minHeap.add(i);
         }

         // K projects tk select krenge 
         for(int i=0; i<k; i++){
            
            // Move all affordable projects from min to Max Heap taki usme se max profit wala choose kr ske.

            while(!minHeap.isEmpty() && capital[minHeap.peek()] <= w){

                int project = minHeap.poll(); //min se nikala
                maxHeap.add(project); //max m dala
            }

             // max heap m koi project na ho
            if (maxHeap.isEmpty()) {
                break;
            }

            // vrna Select project with maximum profit
            int bestProject = maxHeap.poll(); //max heap se nikalange

             // Add its profit to current capital
              w += profits[bestProject];

         }

        return w;
    }
}