class Solution {
    public int[] findErrorNums(int[] nums) {
       int [] freq=new int[nums.length+1];
       int dup=0;
       int miss=0;
       for(int num:nums) {
        freq[num]=freq[num]+1;
       }
       for(int i=0;i<freq.length;i++) {
        if (freq[i]==2) {
            dup=i;
        } else if(freq[i]==0) {
            miss=i;
        }
       }
       return new int[] {dup,miss};
    }
}
