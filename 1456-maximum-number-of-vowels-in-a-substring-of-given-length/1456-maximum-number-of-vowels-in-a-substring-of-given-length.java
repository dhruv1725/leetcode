class Solution {
    public int maxVowels(String s, int k) {
        int left=0;
        int count=0;
        int maxCount=0;
        for(int right=0; right<s.length(); right++){
            if(isVowel(s.charAt(right))){
               count++;
            }
            if(right >= k){
                if(isVowel(s.charAt(left))){
                   count--;
                }
                left++;
            }
            maxCount=Math.max(maxCount,count);
        }
        return maxCount;
    }
    private boolean isVowel(char ch){
        return "aeiou".indexOf(ch) != -1;
    }
}