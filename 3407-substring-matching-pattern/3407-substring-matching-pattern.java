class Solution {
    public boolean hasMatch(String s, String p) {
        int i=0;
        for(String part:p.split("\\*")){
            int j = s.indexOf(part,i);

            if(j == -1){
                return false;
            }

            i=j + part.length();
        }
        return true;
    }
}