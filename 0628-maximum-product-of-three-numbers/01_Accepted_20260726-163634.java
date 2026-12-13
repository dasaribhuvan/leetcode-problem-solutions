class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int n=nums.length-1;
        int num1=nums[i]*nums[i+1]*nums[n];
        int num2=nums[n]*nums[n-1]*nums[n-2];

        return Math.max(num1,num2);
    }
}