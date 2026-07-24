class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        backtrack(0,nums,new ArrayList<>(),ans);
        return ans;
    }
    private void backtrack(int index,int[] nums,List<Integer> set,List<List<Integer>> ans){
        ans.add(new ArrayList<>(set));
        
        for(int i=index;i<nums.length;i++){
            set.add(nums[i]);
            backtrack(i+1,nums,set,ans);
            set.remove(set.size()-1);
        }

    }
}