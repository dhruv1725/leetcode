class Solution {
    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int key:candyType){
            map.put(key,map.getOrDefault(key,0)+1);
        }
        int candyeat = n /2;
        if(map.size() >= candyeat){
            return candyeat;
        }
        return map.size();
    }
}