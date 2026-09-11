class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        List<Boolean> result = new ArrayList<>();
        int max = 0;
        for (int candie : candies) {
            max = Math.max(max, candie);
        }
        for(int i=0; i<n; i++){
            int totalCandies = candies[i]+extraCandies;
            if(totalCandies >= max){
                result.add(true);
            }else{
                result.add(false);
            }
        }
        return result;

    }
}