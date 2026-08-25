class Solution {
    public int missingMultiple(int[] nums, int k) {
        int n =nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        for(int i =1; i<=nums.length; i++){
            if(!set.contains(k*i)){
                return k*i;
            }
        }
        return k*(n+1);
    }
}