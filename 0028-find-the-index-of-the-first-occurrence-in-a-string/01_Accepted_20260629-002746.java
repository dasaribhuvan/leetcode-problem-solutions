class Solution {
    public int strStr(String haystack, String needle) {
        if (haystack.isEmpty() || needle.isEmpty()) {
            return -1;
        }
        if (haystack.length()<needle.length()) {
            return -1;
        }
     for(int i=0;i<haystack.length();i++) {
        if (haystack.charAt(i)==needle.charAt(0)&&(haystack.length()-i>=needle.length())) {
            if(find(haystack,needle,i)) {
                return i;
            }
        }
     }
     return -1;
    }   
    
    private boolean find(String haystack,String needle,int i){
        for (int j=0;j<needle.length();j++){
            if (haystack.charAt(i)==needle.charAt(j) ) {
    
                i++;
                
            } else {
                return false;
            }
        }
        return true;
    }
}