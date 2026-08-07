class Solution {
    public String majorityFrequencyGroup(String s) {
        int[] count = new int[26];
        for(char c:s.toCharArray()){
            count[c-'a']++;
        }
        HashMap<Integer,StringBuilder> map=new HashMap<>();
        for(int i=0; i<26; i++){
            if(count[i]>0){
                map.put(count[i],map.getOrDefault(count[i],new StringBuilder()).append((char)('a'+i)));
            }
        }
        int maxsize=0;
        int maxfreq=0;
        String ans="";

        for(Map.Entry<Integer,StringBuilder> entry :map.entrySet()){
            int  freq=entry.getKey();
            StringBuilder chars =entry.getValue();
            if(chars.length()>maxsize || chars.length()==maxsize && freq >maxfreq){
                maxfreq=freq;
                maxsize=chars.length();
                ans =chars.toString();
            }
        }
        return ans;
    }
}