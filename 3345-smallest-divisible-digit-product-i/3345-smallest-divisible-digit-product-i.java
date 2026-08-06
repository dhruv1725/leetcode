class Solution {
    public int smallestNumber(int n, int t) {
        while (true) {
            if (product(n) % t == 0) {
                return n;
            }
            n++;
        }
    }

    private int product(int num) {
        int pro = 1;
        while(num > 0) {
            pro *= (num % 10);
            num /= 10;
        }
        return pro;
    }
}