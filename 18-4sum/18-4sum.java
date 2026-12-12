// Last updated: 12/12/2026, 11:50:40 PM
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for(int i = 0; i< n-3; i++){
             if(i > 0 && nums[i] == nums[i-1]){ //To skip duplicates
                    continue;
                    }    
            
            for(int j =i+1; j< n-2; j++){
             if(j > i+1 && nums[j] == nums[j-1]){ //To skip duplicates
                    continue;
                     }

                int left = j+1;
                int right = n-1;

                while( left < right){

                    long sum =  (long)nums[i] + nums[j] + nums[left] + nums[right];

                    if(sum == target){
                        ans.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));

                        left++;
                        right--;

         // Skip duplicate left elements
                 while(left < right && nums[left] == nums[left-1]) {
                        left++;
                        }

        // Skip duplicate right elements
                 while(left < right && nums[right] == nums[right+1]) {
                        right--;
                        }
                    }
                    else if(sum < target){
                        left++;
                    }
                    else{
                        right--;
                    }
                }
            }
        }
        return ans;
    }
}