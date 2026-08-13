class Solution {
    public int longestSubarray(int[] nums) {
        int left=0;
        int ones=0;
        int zeros=0;
        int count=0;
        for(int right=0; right<nums.length; right++){
            if(nums[right] != 0){
               ones++;
            }
            if(nums[right] == 0){
                zeros++;
            }
            if(ones==nums.length){
                return nums.length-1;
            }
            while(zeros > 1){
                if(nums[left] == 0){
                    zeros--;
                }else{
                    ones--;
                }
                left++;
            }
            count=Math.max(count,ones);
        }
        return count;
    }
}