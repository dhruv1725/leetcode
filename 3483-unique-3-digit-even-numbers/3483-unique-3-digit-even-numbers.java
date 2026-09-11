class Solution {
    public int totalNumbers(int[] digits) {
        Set<Integer> set = new HashSet<>();

        for (int a = 0; a < digits.length; a++) {
            for (int b = 0; b < digits.length; b++) {
                for (int c = 0; c < digits.length; c++) {
                    if (a == b || b == c || c == a) {
                        continue;
                    }
                    if (digits[a] == 0) {
                        continue;
                    }
                    if (digits[c] % 2 != 0) {
                        continue;
                    }
                    int num = digits[a] * 100 + digits[b] * 10 + digits[c];
                    set.add(num);
                }
            }
        }
        return set.size();
    }
}