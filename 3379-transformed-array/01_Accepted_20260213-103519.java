class Solution {
    public int[] constructTransformedArray(int[] nums) {
        int[] temp=new int[nums.length];
        int n=nums.length;
        for(int i=0;i<n;i++) {
            int index= (i + nums[i])%n;
            if(index < 0) {
                index=(index+n);
            }   
            temp[i]=nums[index];
        }
        return temp;
    }
}