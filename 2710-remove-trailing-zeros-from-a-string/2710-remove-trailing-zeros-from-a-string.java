class Solution {
    public String removeTrailingZeros(String num) {
        StringBuilder sb = new StringBuilder();
        int n=num.length()-1;
        int i=n;
        while(i>=0){
            if(num.charAt(i)!='0'){
              int m = i;
              break;
            }
            i--;
        }
        for(int j=0;j<=i;j++){
            sb.append(num.charAt(j));
        }
        return sb.toString();
    }
}