class Solution {
    public int[] rearrangeArray(int[] nums) {
        int po=0;
        int ne=1;
        int[] result=new int[nums.length];
        for (int i=0;i<nums.length;i++) {
            if (nums[i] > 0) {
                result[po]=nums[i];
                po += 2;
            }
            else {
                result[ne]=nums[i];
                ne += 2;
            }
        }
        return result;

        }
    }