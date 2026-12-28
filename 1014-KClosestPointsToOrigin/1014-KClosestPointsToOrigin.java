// Last updated: 12/28/2026, 7:56:01 PM
class Solution {
    public int[][] kClosest(int[][] points, int k) {

        // Step 1: Create Max Heap
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                (b[0] * b[0] + b[1] * b[1]), //d= x^2 + y^2
                (a[0] * a[0] + a[1] * a[1])   //why do (b,a) bcz gives max first.
            )
        );

        // Step 2: Traverse all points
        for (int[] point : points) {

            pq.add(point);

            // Maintain only k closest points
            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Step 3: Store answer
        int[][] ans = new int[k][2]; //ek no. of rows and no. of col are 2(x,y).

        int index = 0;

        while (!pq.isEmpty()) {
            ans[index++] = pq.poll();
        }

        return ans;
    }
}

       