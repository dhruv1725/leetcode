class Solution {
    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        HashSet<Integer> map = new HashSet<>();
        for(int key:candyType){
            map.add(key);
        }
        int candy = n /2;
        return map.size() >= candy ? candy:map.size();
    }
}