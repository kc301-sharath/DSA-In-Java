class Solution {
    public boolean validMountainArray(int[] arr) {
        int j = 0;
        boolean dec = false;
        boolean inc = false;

        if (arr.length < 3) {
            return false;
        }

        for (int i = 1; i < arr.length; i++) {

            if (arr[j] < arr[i]) {

                if (dec == true) {
                    return false;
                }

                inc = true;

            } 
            else if (arr[j] > arr[i]) {

                if (inc == false) {
                    return false;
                }

                dec = true;

            } 
            else {
                return false;
            }

            j++;
        }

        return inc && dec;
    }
}