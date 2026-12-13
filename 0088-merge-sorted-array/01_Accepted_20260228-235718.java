class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int index=0;
       for(int i = 0; i < n ; i++) {
            nums1[i + m] = nums2[index];
            index++;
       }
    Arrays.sort(nums1);
}
}