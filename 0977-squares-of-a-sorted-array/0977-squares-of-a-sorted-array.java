class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] result =new int[nums.length];

        int left=0;
        int right=nums.length-1;

        for(int i=nums.length-1; i>=0; i--){
            int leftsqr =nums[left]*nums[left];
            int rightsqr=nums[right]*nums[right];

            if(leftsqr > rightsqr){
                result[i]=leftsqr;
                left++;
            }else{
                result[i]=rightsqr;
                right--;
            }
            
        }
        return result;
    }
}
