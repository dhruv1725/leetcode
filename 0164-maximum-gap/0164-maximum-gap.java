class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        int i = 0;
        int gap = 0;
        int maxgap = 0 ;
        if(nums.length < 2){
            return 0;
        }
        for(int j = i+1; j<nums.length; j++){
            gap =(nums[j] - nums[i]);
            maxgap=Math.max(maxgap,gap);
            i++;
        }
        return maxgap;
    }
}