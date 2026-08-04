class Solution {
    public String shortestPalindrome(String s) {
      String rev = new StringBuilder(s).reverse().toString();
      String str = s + "#" + rev;
      int[] lsp = new int[str.length()];  

      for(int i=1; i<str.length(); i++){
        int j = lsp[i-1];
        while(j>0 && str.charAt(i)!=str.charAt(j)){
            j=lsp[j-1];
        }
        if(str.charAt(i)==str.charAt(j)){
            j++;
        }
        lsp[i]=j;

      }
      int longest =lsp[str.length()-1];
      String suffix=s.substring(longest);
      return new StringBuilder(suffix).reverse().toString()+s;
    }
}