class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> lst=new HashSet<>();
        for(int a=0;a<nums.length;a++) {
            for(int b=a+1;b<nums.length;b++) {
                Set<Long> set=new HashSet<>();
                for(int c=b+1;c<nums.length;c++) {
                    long f=(long)target-nums[a] - nums[b] - nums[c];
                    if (set.contains(f)) {
                        List<Integer> list=Arrays.asList(nums[a], nums[b], nums[c],(int)f);
                        Collections.sort(list);
                        lst.add(list);
                    }
                        set.add((long)nums[c]);
                    
                }
            }
        }
        return new ArrayList<>(lst);
    }
}