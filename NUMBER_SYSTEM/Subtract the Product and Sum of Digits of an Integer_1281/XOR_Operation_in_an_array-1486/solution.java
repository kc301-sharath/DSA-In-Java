class Solution {
    public int xorOperation(int n, int start) {
        int sum=0;
        int[] nums=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=start+2*i;
        }
        sum=nums[0];
        for(int i=1;i<=nums.length-1;i++){
            sum=sum^nums[i];
        }
        return sum;
    }
}