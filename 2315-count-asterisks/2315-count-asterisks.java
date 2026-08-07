class Solution {
    public int countAsterisks(String s) {
        int count=0;
        int pair=0;
        for(char c:s.toCharArray()){
            if(c=='*' && pair % 2 == 0){
                count++;
            }
            if(c=='|'){
                pair++;
            }

        }
        return count;
    }
}