class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int[] count = new int[26];

        // Count characters in s
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < target.length(); i++) {
            int t = target.charAt(i) - 'a';

            // Try to put the same character
            if (count[t] > 0) {
                ans.append(target.charAt(i));
                count[t]--;
            } else {
                // Cannot match target anymore.
                // Find the smallest character greater than target[i].
                for (int c = t + 1; c < 26; c++) {
                    if (count[c] > 0) {
                        ans.append((char) ('a' + c));
                        count[c]--;

                        // Add remaining characters in sorted order
                        for (int j = 0; j < 26; j++) {
                            while (count[j] > 0) {
                                ans.append((char) ('a' + j));
                                count[j]--;
                            }
                        }

                        return ans.toString();
                    }
                }

                // Need to backtrack if no greater character here
                break;
            }
        }

        // Backtracking version
        for (int i = ans.length() - 1; i >= 0; i--) {
            count[ans.charAt(i) - 'a']++;

            int t = target.charAt(i) - 'a';

            for (int c = t + 1; c < 26; c++) {
                if (count[c] > 0) {
                    StringBuilder result = new StringBuilder(target.substring(0, i));
                    result.append((char) ('a' + c));
                    count[c]--;

                    for (int j = 0; j < 26; j++) {
                        while (count[j] > 0) {
                            result.append((char) ('a' + j));
                            count[j]--;
                        }
                    }

                    return result.toString();
                }
            }
        }

        return "";
    }
}
