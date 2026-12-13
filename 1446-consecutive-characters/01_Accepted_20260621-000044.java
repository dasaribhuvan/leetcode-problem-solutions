class Solution {
    public int maxPower(String s) {
        int count=1;
        char pr=' ';
        int max=0;
        for(char ch:s.toCharArray()) {
            if(pr==ch) {
                count++;
            } else {
                pr=ch;
                count=1;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}