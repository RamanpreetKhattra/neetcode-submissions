class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()){
            return false;
        }
        int freq[]=new int[26];
        int winFreq[]=new int[26];
        int k= s1.length();
        int left=0;int right=k-1;

        for(int i=0;i<k;i++){
            freq[s1.charAt(i)-'a']++;
            winFreq[s2.charAt(i)-'a']++;
        }

        boolean result =Arrays.equals(freq,winFreq);
        if(result==true){
            return true;
        }

        while(right<s2.length()-1){
            winFreq[s2.charAt(left)-'a']--;
            right++;
            winFreq[s2.charAt(right)-'a']++;;
            left++;
            result =Arrays.equals(freq,winFreq);
            if(result==true){
                return true;
            }
        }
        return false;
    }
}
