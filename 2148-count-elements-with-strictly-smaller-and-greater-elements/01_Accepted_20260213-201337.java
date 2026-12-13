class Solution {
    public int countElements(int[] nums) {
        int count=0;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for (int num : nums) {
            min=Math.min(min,num);
            max=Math.max(max,num);
        }
        for (int i=0;i<nums.length;i++) {
            if(nums[i] > min && nums[i] < max) {
                count++;
            }
        }
        return count;
    }
}