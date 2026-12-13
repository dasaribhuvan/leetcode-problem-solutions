class Solution {
    public String longestPalindrome(String s) {
        int l=0;int r=0;int max=1;
        for (int i=0;i<s.length();i++) {
            for (int j=i+1;j<s.length();j++) {
                if (isPal(s,i,j)) {
                        if(max<(j-i+1)) {
                            max=j-i+1;
                            l=i;
                            r=j;
                        }
                }
            }
        }
        StringBuilder str=new StringBuilder();
        for (int i=l;i<=r;i++) {
            str.append(s.charAt(i));
        } 
        return str.toString();
    }
    private boolean isPal(String s,int i, int j) {
        while (i<j) {
            if (s.charAt(i)!=s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}