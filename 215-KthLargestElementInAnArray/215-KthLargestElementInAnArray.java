// Last updated: 12/27/2026, 11:19:18 PM
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();

        int n = nums.length;

        for(int i=0; i<k; i++){
            pq.add(nums[i]);
        }
        for(int i=k; i<n; i++){
            if(nums[i] > pq.peek()){
                pq.poll();
                pq.add(nums[i]);
            }
        }
       return pq.peek(); 
    }
}