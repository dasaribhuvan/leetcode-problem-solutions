class Solution {
    public int missingNumber(int[] nums) {
     int i=0;
     Arrays.sort(nums);
     for(int j=0;j<nums.length;j++) {
        if (nums[j] != i) {
            break;
        }
        i++;
     }   
     return i;
    }
}