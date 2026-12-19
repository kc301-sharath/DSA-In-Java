class Solution {
    public boolean isSameAfterReversals(int num) {
     int rem1=0;
     int rem2=0;
     int rev1=0;
     int rev2=0;
     int num1=num;
     while(num1>0){
        rem1=num1%10;
        rev1=rev1*10+rem1;
        num1=num1/10;
     }   
    int rev11=rev1;
     while(rev11>0){
        rem2=rev11%10;
        rev2=rev2*10+rem2;
        rev11=rev11/10;

     }
     if(rev2==num){
        return true;
     }
     else{
         return false;
     }
    
    }
}