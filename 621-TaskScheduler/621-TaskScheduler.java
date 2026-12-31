// Last updated: 12/31/2026, 8:46:18 PM
class Solution {
    public int leastInterval(char[] tasks, int n) {

    //Freq count krre h har letter ki.
        int[] freq = new int[256];

        for(char ch:tasks){
            freq[ch - 'A']++; //freq count.
        }
        
        //Creating max heap to add frequencies.

        PriorityQueue<Integer> pq =  new PriorityQueue<>(Collections.reverseOrder());

    // Add all frequencies to Max Heap

        for(int count : freq){
            if(count > 0){
                pq.add(count);
            }
        }

        // Calculate total CPU intervals or total seats(student case)

           int time = 0 ; //total seats 

        while(!pq.isEmpty()){

        // ek cycle main kitni seats ke baad baith skte h
           int cycle = n + 1;

          // total students seated

          int taskcount = 0;

           // Store frequencies jo left hongi
           List<Integer> temp = new ArrayList<>();

           while(cycle > 0 && !pq.isEmpty()){ //seating round ke andar and !empty.

           int currfreq = pq.poll();

           //agr freq left h toh 
           if(currfreq > 1){
            temp.add(currfreq - 1); //add krke uski 1 freq km krenge.
           }
             taskcount++;
             cycle--;
           }

              // Put remaining frequencies back into Max Heap
                pq.addAll(temp);

            // agr task bche h toh 
            if (!pq.isEmpty()) {
                time += n + 1; //next konsi seat pe ayega 
            } else {
                // Last cycle: count only actual tasks, no idle
                time += taskcount;
            }

        }
        return time;
    }
}