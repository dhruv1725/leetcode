class Solution {
    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        HashSet<Integer> map = new HashSet<>();
        for(int key:candyType){
            map.add(key);
        }
        int candyeat = n /2;
        if(map.size() >= candyeat){
            return candyeat;
        }
        return map.size();
    }
}