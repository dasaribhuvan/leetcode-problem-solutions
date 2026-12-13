class Solution {
    public int maxProduct(int[] nums) {
        int curpos=nums[0];
        int curneg=nums[0];
        int ans=nums[0];
        for(int i=1;i<nums.length;i++) {
            int temp=curpos;
            curpos=Math.max(nums[i],Math.max(nums[i]*curpos,nums[i]*curneg));
            curneg=Math.min(nums[i],Math.min(nums[i]*temp,nums[i]*curneg));
            ans=Math.max(ans,curpos);
        }
        return ans;
    }
}