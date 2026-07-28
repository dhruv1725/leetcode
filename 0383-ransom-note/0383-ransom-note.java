class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] freq = new int[26];
        for(char ch:magazine.toCharArray()){
            freq[ch-'a']++;
        }
        for(int i=0;i<ransomNote.length();i++){
            if(freq[ransomNote.charAt(i)-'a'] > 0){
                freq[ransomNote.charAt(i)-'a']--;
            }
            else{
                return false;
            }
        }
        return true;

    }
}