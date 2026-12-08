class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer>map1=new HashMap<>();
        Map<Character,Integer>map2=new HashMap<>();
        char[] arr1=s.toCharArray();
        char[] arr2=t.toCharArray();
        if(s.length()!=t.length()){
            return false;
        }
        for(char c:arr1){
            if(map1.containsKey(c)){
                map1.put(c,map1.getOrDefault(c,0)+1);
            }
            else{
            map1.put(c,1);
            }

            }
            for(char d:arr2){
                if(map2.containsKey(d)){
                    map2.put(d,map2.getOrDefault(d,0)+1);
                }
                else{
                map2.put(d,1);
                }
            }
            for(Map.Entry<Character,Integer> entry:map1.entrySet()){
                char key=entry.getKey();
                int value=entry.getValue();
                if(value!=map2.getOrDefault(key,0)){
                    return false;
                }
            }
            return true;
        }
    }
