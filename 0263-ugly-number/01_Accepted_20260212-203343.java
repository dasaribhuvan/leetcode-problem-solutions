class Solution {
    public boolean isUgly(int n) {
        if (n == 1) {
            return true;
        }
        if (n <= 0) {
            return false;
        }
        int[] arr={2,3,5};

        for(int pr : arr) {
            while (n % pr == 0) {
                n=n/pr;
            }
        }
        return n==1;
    }
}