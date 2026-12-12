class Solution {
    public int sumOfUnique(int[] nums) {
        int sum=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            if(map.containsKey(i)){
                map.put(i,map.getOrDefault(i,0)+1);
            }
            else{
                map.put(i,1);
            }
        }
        for(int i:nums){
            if(map.get(i)==1){
                sum+=i;
            }
        }
        return sum;
    }
}