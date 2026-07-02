class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.length() == 0) {
            return 0;
        }
        int[] lps = buildLsp(needle);
        int i = 0;
        int j = 0;

        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) {
                    return i - j;
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return -1;
    }

    private int[] buildLsp(String pattern) {
        int[] lsp = new int[pattern.length()];

        int len = 0;
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lsp[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lsp[len - 1];
                } else {
                    lsp[i] = 0;
                    i++;
                }
            }
        }
        return lsp;

    }
}