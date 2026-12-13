class Solution {
    public int minimumDeletions(int[] nums) {
        if(nums.length==1) {
            return 1;
        }
        int[] arr=nums.clone();
        Arrays.sort(arr);
        int min=arr[0];
        int max=arr[arr.length-1];
        int minIndex=0;
        int maxIndex=0;
        for(int i=0;i<nums.length;i++) {
            if(nums[i]==min) {
                minIndex=i;
            } else if(nums[i]==max) {
                maxIndex=i;
            }
        }
       int left=Math.min(minIndex,maxIndex);
       int right=Math.max(minIndex,maxIndex);
       int delfromleft=right+1;
       int delfromright=nums.length-left;
       int delfrombothsides=(left+1)+(nums.length-right);

    return Math.min(delfromleft,Math.min(delfromright,delfrombothsides));
    }
}