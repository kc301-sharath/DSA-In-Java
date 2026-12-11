class Solution {
    public int numJewelsInStones(String jewels, String stones) {

        Map<Character, Integer> map = new HashMap<>();
        int sum = 0;
        for (char c : stones.toCharArray()) {
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            }
            else{
                map.put(c, 1);
            }
            
        }
        for (char d : jewels.toCharArray()) {
            if (map.containsKey(d)) {
                sum += map.get(d);
            }
           
        }
        return sum;

    }
}