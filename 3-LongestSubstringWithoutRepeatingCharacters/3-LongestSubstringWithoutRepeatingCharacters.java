// Last updated: 12/18/2026, 8:52:35 PM
class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashMap<Character, Integer> map = new HashMap<>(); 
        int n = s.length();
        int left = 0;
        int maxlen = 0;

        for(int right = 0; right <n; right++){
            char ch = s.charAt(right); //ADD krte rhenge character

         //1. kya character map m hai ? 2.char nikala and dekh ki vo >= hai left se toh shrink kro.
            if(map.containsKey(ch) && map.get(ch) >= left){
                left = map.get(ch) + 1;
                }
                map.put(ch, right);
               maxlen = Math.max(maxlen, right - left + 1); 
        }
        return maxlen;
    }
}