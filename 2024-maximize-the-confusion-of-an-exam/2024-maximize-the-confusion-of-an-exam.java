class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
       int[] freq = new int[26];
       int left=0;
       int maxfreq=0;
       int maxlength=0;
       for(int right=0; right<answerKey.length(); right++){
        freq[answerKey.charAt(right)-'A']++;

        maxfreq=Math.max(maxfreq,freq[answerKey.charAt(right)-'A']);

        int windowsize = right - left + 1;
        int replacements = windowsize - maxfreq;

        if(replacements > k){
            freq[answerKey.charAt(left)-'A']--;
            left++;
        }
        maxlength = Math.max(maxlength,right-left+1);


       }
       return maxlength;
    }
}