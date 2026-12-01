class Solution {
    public int characterReplacement(String s, int k) {
        int freq[]=new int[26];

        int maxlen=0;
        int left=0;int right=0;
        

        while(left<s.length() && right<s.length()){
            freq[s.charAt(right)-'A']++;
            int window = right-left+1;
            int maxFreq = 0;
            for (int count : freq) {
                maxFreq = Math.max(maxFreq, count);
            }
            int repl=window-maxFreq;
            while(repl>k){
                freq[s.charAt(left)-'A']--;
                left++;
                window = right-left+1;
                maxFreq = 0;
                for (int count : freq) {
                    maxFreq = Math.max(maxFreq, count);
                }
                repl=window-maxFreq;
            }
            maxlen=Math.max(maxlen,window);
            right++;
        }
        return maxlen;
    }
}
