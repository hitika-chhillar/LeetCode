// Last updated: 12/17/2026, 4:45:10 PM
class Solution {
    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> freq = new HashMap<>();
        int n = fruits.length;
        int low =0;
        int maxlen = -1;

        for(int high =0; high<n; high++){
            int ch = fruits[high];

            freq.put(ch, freq.getOrDefault(ch, 0 )+1);

            while(freq.size() > 2){
                int leftchar = fruits[low];

                freq.put(leftchar, freq.get(leftchar)-1);

                if(freq.get(leftchar) == 0){
                    freq.remove(leftchar);
                }
                low++;
            }
           if(freq.size()<= 2){
            int len = high - low + 1;
            maxlen= Math.max(maxlen, len);
           }
        }
        return maxlen;
    }
}