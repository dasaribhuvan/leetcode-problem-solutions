class Solution {
    public int subarraysDivByK(int[] nums, int k) {
         Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int ps=0;
        for(int i : nums) {
            ps+=i;
            int rem=ps%k;
            if(rem<0) {
                rem+=k;
            }
            count+=map.getOrDefault(rem,0);
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        return count;
    }
}