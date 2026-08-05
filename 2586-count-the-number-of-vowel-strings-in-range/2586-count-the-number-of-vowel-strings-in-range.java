class Solution {
    public int vowelStrings(String[] words, int left, int right) {
        int count=0;
        for(int i=left; i<=right; i++){
            String word=words[i];
            int n=word.length()-1;
            if(isVowel(word.charAt(0)) && isVowel(word.charAt(n))){
                count++;
            }
        }
        return count;
    }
    private boolean isVowel(char ch){
        return "aeiou".indexOf(ch) != -1;
    }
}