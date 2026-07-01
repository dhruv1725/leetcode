class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        int[] arr = new int[n];
        int len = 0;
        int i = 1;
        while (i < n) {
            if (s.charAt(i) == s.charAt(len)) {
                arr[i++] = ++len;
            } else if (len > 0) {
                len = arr[len - 1];
            } else {
                arr[i++] = 0;
            }
        }
        int longestPrefixSuffix = arr[n - 1];
        return longestPrefixSuffix > 0 &&
                n % (n - longestPrefixSuffix) == 0;
    }
}