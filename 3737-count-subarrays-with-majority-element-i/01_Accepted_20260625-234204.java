class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        
    
        int count=0;

        for (int l=0;l<nums.length;l++){
            HashMap<Integer,Integer> map=new HashMap<>();
            for (int r=l;r<nums.length;r++) {
                map.put(nums[r],map.getOrDefault(nums[r],0)+1);
                int len=r-l+1;

            if (map.containsKey(target) && map.get(target)>len/2.0) {
                
               count++;
            } 
        }
        }
        return count;
    }
}