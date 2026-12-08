class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        for (char c : arr1) {
            if (map.containsKey(c)) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            } else {
                map.put(c, 1);
            }
        }
        for (char d : arr2) {
            if (map.containsKey(d)) {
                map.put(d, map.getOrDefault(d, 0) - 1);
            } else {
                map.put(d, 0);
            }
        }
        if (s.length() != t.length()) {
            return false;
        }
        for (int value : map.values()) {
            if (value != 0) {
                return false;
            }
        }

        return true;

    }
}