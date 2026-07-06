class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<>();
        if(s.length()<p.length())return ans;

        int[] count=new int[26];
        for(char ch:p.toCharArray()){
            count[ch-'a']++;
        }

        int left=0;
        int right=0;
        int need=p.length();
        while(right<s.length()){
            char ch=s.charAt(right);

            if(count[ch-'a']>0){
                need--;
            }
            count[ch-'a']--;
            right++;

            if(need==0){
                ans.add(left);
            }

            if(right-left==p.length()){
                char leftChar=s.charAt(left);

                if(count[leftChar-'a']>=0){
                    need++;
                }
                count[leftChar-'a']++;
                left++;
            }
        }
        return ans;
    }
}