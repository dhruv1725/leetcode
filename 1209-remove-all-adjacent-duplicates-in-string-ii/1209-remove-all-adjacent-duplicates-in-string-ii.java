class Solution {
    public String removeDuplicates(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int[] count = new int[s.length()];

        for(char ch:s.toCharArray()){
            sb.append(ch);
            int n = sb.length();
            
            if(n>1 && sb.charAt(n-1) == sb.charAt(n-2)){
                count[n-1] = count[n-2]+1;
            }else{
                count[n-1]=1;
            }
            if(count[n-1]==k){
                sb.delete(n-k,n);
            }

        }
        return sb.toString();
    }
}