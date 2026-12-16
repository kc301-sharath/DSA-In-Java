package Subtract_the_product_&_sumof_an_integer-1281;

class Solution {
    public int subtractProductAndSum(int n) {
     int sum=0;
     int product=1;
            while(n>0){
        int rem=n%10;
        n=n/10;
        product=product*rem;;
        sum+=rem;
     }   
     return product-sum;
    }
}