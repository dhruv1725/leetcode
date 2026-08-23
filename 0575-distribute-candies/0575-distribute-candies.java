class Solution {
    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        int maxCandy = n / 2;
        HashSet<Integer> map = new HashSet<>();
        for(int key:candyType){
            map.add(key);
        }
        return map.size() < maxCandy ? map.size(): maxCandy;
    }
}