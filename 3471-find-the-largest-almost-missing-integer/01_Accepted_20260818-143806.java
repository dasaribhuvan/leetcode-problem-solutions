class Solution {
    public int largestInteger(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        
        int max=-1;
        if(k==1) {
            for(int i: map.keySet()) {
                if(map.get(i)==1) {
                max=Math.max(max,i);
                }
            }
            return max;
        }
        if(k==nums.length) {
            for(int i=0;i<nums.length;i++) {
                if(nums[i]>max) {
                    max=nums[i];
                }
            }
            return max;
        }
        if(1< k && k< nums.length) {
            if(map.get(nums[0])==1) {
                max=Math.max(nums[0],max);
            } if(map.get(nums[nums.length-1])==1){
                max=Math.max(nums[nums.length-1],max);
            }
            return max;
        }
        return max;
        }
    }
