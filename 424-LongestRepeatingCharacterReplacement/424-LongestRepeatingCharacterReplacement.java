// Last updated: 12/18/2026, 10:35:24 PM
class Solution {
    public int characterReplacement(String s, int k) {

        int[] freq = new int[256];
        int n = s.length();
        int left = 0;
        int maxfreq = 0;
        int maxlen = 0;

        for(int right = 0; right<n; right++){
            char ch = s.charAt(right);

            freq[ch - 'A']++;
            maxfreq = Math.max(maxfreq, freq[ch - 'A']);

            int changes = (right - left + 1) - maxfreq; //Kitne change chiye hume

            if(changes > k){ //agr changes zada krne h jitne kr skte h usse toh shrink

                freq[s.charAt(left) - 'A']--;
                left ++;
            }
            maxlen = Math.max(maxlen, right-left+1);
        } 
     return maxlen;   
    }
}