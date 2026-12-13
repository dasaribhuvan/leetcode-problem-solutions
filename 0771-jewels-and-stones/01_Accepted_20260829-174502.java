class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int[] cap=new int[26];
        int[] sma=new int[26];
        for(char c: jewels.toCharArray()) {
            if(Character.isUpperCase(c)) {
                cap[c-'A']++;
            }
            else {
                sma[c-'a']++;
            }
        }
        int count=0;
        for(char c:stones.toCharArray()) {
            if(Character.isUpperCase(c) && cap[c-'A'] > 0) {
                count++;
            }
            else if (Character.isLowerCase(c) && sma[c-'a']>0) {
                count++;
                }
            
        }
    return count;
    }
}