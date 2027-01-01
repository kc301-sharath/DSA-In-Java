class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans=new int[2*nums.length];
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            ans[i]=nums[i];
        }
        int k=0;
        for(int j=n;j<ans.length;j++){
            ans[j]=nums[k];
            k++;
        }
        return ans;
    }
}