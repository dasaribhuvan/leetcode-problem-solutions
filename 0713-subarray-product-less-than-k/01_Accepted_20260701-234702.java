class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n=nums.length;
        int l=0;
        double product=1;
        int count=0;
        if (k<=1) {
            return 0;
        }
        for(int i=0;i<n;i++) {
            product*=nums[i];
        }
        if(product<k) {
            return (n*(n+1))/2;
        }
        product=1;
        for(int r=0;r<n;r++) {
            product*=nums[r];
            while(product>=k) {
                count+=(n-r);
                product=product/nums[l];
                l++;
            }
        }
        return ((n*(n+1))/2)-count;
    }
}