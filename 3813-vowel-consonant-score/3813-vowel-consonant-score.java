class Solution {
    public int vowelConsonantScore(String s) {
        int vowels=0;
        int consonants=0;
        for(char ch:s.toCharArray()){
            if(Character.isLetter(ch)){
                if("aeiou".indexOf(ch)!=-1){
                    vowels++;
                }else{
                    consonants++;
                }
            }
        }
        return consonants==0?0:vowels/consonants;

    }
}