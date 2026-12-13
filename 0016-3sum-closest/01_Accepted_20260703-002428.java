class Solution {
    public int threeSumClosest(int[] nums, int target) {
     int min_diff=Integer.MAX_VALUE;
     int closest=0;
     for(int i=0;i<nums.length;i++) {
        for(int j=i+1;j<nums.length;j++) {
            for(int k=j+1;k<nums.length;k++) {
               int csum=nums[i]+nums[j]+nums[k];
                int cabs=Math.abs(csum-target);
                if(cabs<min_diff) {
                    min_diff=cabs;
                    closest=csum;
                }
            }
        }
     }
     return closest;   
    }
}