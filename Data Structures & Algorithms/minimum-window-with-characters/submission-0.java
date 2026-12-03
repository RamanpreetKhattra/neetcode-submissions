class Solution {
    public String minWindow(String s, String t) {
        int tarFreq[]=new int[128];
        int sFreq[]= new int[128];

        int minlen=s.length()+1;;
        for(int i=0;i<t.length();i++){
            tarFreq[t.charAt(i)]++;
        }
        int left=0;
        int right=0;
        int startIdx=0;
        while(right<s.length()){
            boolean valid = true;
            
            sFreq[s.charAt(right)]++;
            for (int i = 0; i < 128; i++) {
                if (sFreq[i] < tarFreq[i]) {
                    valid = false;
                    break;
                }
            }
            while(valid==true){
                int len=right-left+1;
                if(len<minlen){
                    startIdx=left;
                    minlen=len;
                }
                sFreq[s.charAt(left)]--;
                left++;
                for (int i = 0; i < 128; i++) {
                    if (sFreq[i] < tarFreq[i]) {
                        valid = false;
                        break;
                    }
                }
            }
            right++;

        }
        if (minlen > s.length()) {
            return "";
        }
        return s.substring(startIdx,startIdx+minlen);
    }
}
