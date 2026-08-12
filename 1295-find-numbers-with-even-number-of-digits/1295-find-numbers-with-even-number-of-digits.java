class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        
        for(int num:nums){
            if(countDigits(num) % 2 == 0){
              count++;
            }
        }
        return count;
    }
    private int countDigits(int num){
        int digit =0;
        while(num > 0){
            digit++;
            num /= 10;
        }
        return digit;
    }
}