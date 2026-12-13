class Solution {
    public long gcdSum(int[] nums) {
        int max=0;
        long sum=0;
        for(int i=0;i<nums.length;i++) {
            max=Math.max(nums[i],max);
            nums[i]=GCD(nums[i],max);
        }
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        while(i<j) {
            sum+=GCD(nums[i],nums[j]);
            i++;
            j--;
        }
        return sum;
    }
    private int GCD(int a, int b) {
        while(b!=0) {
            int temp=b;
            b=a%b;
            a=temp;
        }
        return Math.abs(a);
    }
}