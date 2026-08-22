class Solution {
    public boolean checkDivisibility(int n) {
        int digitsum = 0;
        int digitproduct = 1;
        int num = n;
        while (num > 0) {
            digitsum += num % 10;
            digitproduct *= num % 10;
            num /= 10;
        }
        int sum = digitsum + digitproduct;
        return n % sum == 0;
    }
}