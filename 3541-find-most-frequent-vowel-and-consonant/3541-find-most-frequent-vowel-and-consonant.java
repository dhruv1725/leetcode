class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer> map= new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int consonant=0;
        int vowel=0;
        for(char ch:s.toCharArray()){
            if(isVowel(ch)){
                vowel = Math.max(vowel,map.get(ch));
            }
            else{
                consonant= Math.max(consonant,map.get(ch));
            }
        }
        return vowel + consonant;

    }
    private boolean isVowel(char ch){
        return "aeiou".indexOf(ch) != -1;
    }
}