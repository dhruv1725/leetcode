class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        List<String> result = new ArrayList<>();
        
        int[] required = new int[26];


        for(String word:words2){ 
            int[] count = getCount(word);

            for(int i=0; i<26; i++){
               required[i] = Math.max(required[i], count[i]);
            }
        }

        for(String word:words1){
            int[] count = getCount(word);

            boolean flag =true;

            for(int i=0; i<26; i++){
               if(count[i] < required[i]){
                flag = false;
                break;
               }
            }

            if(flag){
                result.add(word);
            }
        }
        return result;
    } 
    private int[] getCount(String word){
        int[] count = new int[26];
        for(char c :word.toCharArray()){
            count[c - 'a']++;
        }
        return count;
    }
}