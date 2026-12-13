class Solution {
    public long[] sumOfThree(long num) {
       if(num%3==0) {
        long z=num/3;
        return new long[]{z-1,z,z+1};
       }
       else {
        return new long[]{};
       } 
    }
}