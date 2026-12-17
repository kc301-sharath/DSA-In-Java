class Solution {
    public int maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        int index1 = 0;
        int index2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max1) {
                max1 = nums[i];
                index1 = i;
            }
        }
        for (int j = 0; j < nums.length; j++) {
            if (j != index1 && nums[j] > max2) {
                max2 = nums[j];
                index2 = j;
            }

        }
        int product = 0;
        product = (nums[index1] - 1) * (nums[index2] - 1);

        return product;
    }
}