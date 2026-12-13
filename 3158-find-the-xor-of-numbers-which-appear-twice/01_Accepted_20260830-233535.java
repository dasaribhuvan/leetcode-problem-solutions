class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer> list=new ArrayList<>();
        for(int i:map.keySet()) {
            if(map.get(i)==2) {
                list.add(i);
            }
        }
        Integer[] arr = list.toArray(new Integer[0]);
        if(arr.length==0) {
            return 0;
        }
        int xor=arr[0];
        for(int i=1;i<arr.length;i++) {
            xor=xor^arr[i];
        }
    return xor;
    }
}