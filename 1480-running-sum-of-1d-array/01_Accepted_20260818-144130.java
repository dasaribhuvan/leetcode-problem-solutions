class Solution {
    public int[] runningSum(int[] nums) {
        int[] n=new int[nums.length];
        n[0]=nums[0];
        for(int i=1;i<nums.length;i++) {
            n[i]=nums[i]+n[i-1];
        }
        return n;
    }
}