class Solution {
    public int numberOfSubstrings(String s) {
       int l=0;
       int result=0;
       int [] arr=new int[3];
       for(int r=0;r<s.length();r++) {
        arr[s.charAt(r)-'a']++;
        while(arr[0]>0 && arr[1]>0 && arr[2]>0) {
            result+=s.length()-r;
            arr[s.charAt(l)-'a']--;
            l++;
        }
       } 
       return result;
    }
}