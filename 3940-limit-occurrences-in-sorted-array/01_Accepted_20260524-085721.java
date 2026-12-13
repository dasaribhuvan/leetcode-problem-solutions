class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        ArrayList<Integer> list=new ArrayList<>();
        
        for (int i=1;i<=100;i++) {
            int count=0;
            for(int j=0;j<nums.length;j++) {
                if(i == nums[j] && count<k) {
                    list.add(nums[j]);
                        count++;
                }
            }
        }
        int[] result=new int[list.size()];
        for(int i=0;i<list.size();i++) {
            result[i]=list.get(i);
        }
        
        return result;
    }
}