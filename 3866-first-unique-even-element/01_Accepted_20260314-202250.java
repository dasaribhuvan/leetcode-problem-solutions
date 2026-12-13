class Solution {
    public int firstUniqueEven(int[] nums) {
        HashMap<Integer,Integer> hs=new HashMap<>();
        
        for(int n: nums) {
            hs.put(n,hs.getOrDefault(n,0)+1);
        }
        for(int n:nums) {
            if ((n % 2==0) && (hs.get(n)==1)) {
                return n;
                
            }
        }
        return -1;
        
    }
}