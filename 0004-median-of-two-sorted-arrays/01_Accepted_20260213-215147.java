class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] temp=new int[nums1.length+nums2.length];
        int index=0;
        for(int i=0;i<nums1.length;i++) {
          temp[index]=nums1[i];
          index++;
        }
        index=nums1.length;
        for(int i=0;i<nums2.length;i++) {
            temp[index]=nums2[i];
            index++;
        }
        Arrays.sort(temp);

        int n = temp.length;

        if(n % 2 == 0) {
            int a = temp[(n/2)-1];
            int b= temp[n/2];
            return (a+b)/2.0; 
        }
        return temp[n/2];
    }
}