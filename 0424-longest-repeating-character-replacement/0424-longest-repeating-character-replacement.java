class Solution {
    public int characterReplacement(String s, int k) {
        int freq[] = new int [26];
        int maxfreq = 0;
        int maxwindow = 0;

        int left = 0 ; 
        int right= 0;
        
        for(int i = 0 ;i < s.length(); i++){

            

            freq[s.charAt(right)-'A']++;

            maxfreq = Math.max(maxfreq, freq[s.charAt(right) - 'A']);

            int window=right-left+1;

            if(window-maxfreq > k){
                freq[s.charAt(left)-'A']--;
                left++;
                      }

            window=right-left+1;

             maxwindow = Math.max(window , maxwindow);
            right++;
        }
        return maxwindow;
    }
}