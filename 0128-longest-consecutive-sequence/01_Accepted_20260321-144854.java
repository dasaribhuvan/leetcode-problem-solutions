class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        if (nums.length == 0) {
            return 0;
        }

        for (int i:nums) {
            set.add(i);
        }
        int max=0;
        
        for (int num : set) {
            int count=1;
            if (!set.contains(num-1)) {
                int curr=num;
                while (set.contains(curr+1)) {
                    curr++;
                    count++;
                }
            }
            max=Math.max(max,count);

        }
        return max;
    }
}