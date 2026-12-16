// Last updated: 12/16/2026, 11:09:14 PM
class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int n = nums.length;
        int low = 0;
        int high = 0;
        int sum = 0;
        int minlen = Integer.MAX_VALUE;

       //High start hua len tk gaya jb tk = or greater than target nhi mila
        while(high < n){

            sum+= nums[high]; //sum m high ki values add kr rhe h

            while(sum >= target){ //to fire the elements

                int len = high - low + 1; //to find len of array
                minlen = Math.min(minlen, len);
                sum -=nums[low]; //noe array shrink krenge
                low++;
            }
            high++;
        }
        if(minlen == Integer.MAX_VALUE){
            return 0;
        }
        return minlen;
    }
}