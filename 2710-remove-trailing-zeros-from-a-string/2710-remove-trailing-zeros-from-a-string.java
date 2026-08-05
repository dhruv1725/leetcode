class Solution {
    public String removeTrailingZeros(String num) {
        int n=num.length()-1;
        int i=n;
        while(i>=0 && num.charAt(i)=='0'){
            i--;
        }
        return num.substring(0,i+1);
    }
}