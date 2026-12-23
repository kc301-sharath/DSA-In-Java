class Solution {
    public int maximumCount(int[] nums) {
        int max=0;
        int pos=0;
        int neg=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                neg++;
            }
            else if(nums[i]>0){
                pos++;
            }
            
        }
        if(pos>neg){
            max=pos;
            return max;
        }
        else if(pos==neg){
            max=pos;
            return max;
        }
        
            max=neg;
            return max;
        
    }
}