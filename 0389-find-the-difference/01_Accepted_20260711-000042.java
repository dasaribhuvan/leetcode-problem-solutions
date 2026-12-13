class Solution {
    public char findTheDifference(String s, String t) {
        char ch=' ';
        int [] arr=new int[26];
        for(int i=0;i<s.length();i++) {
            arr[s.charAt(i)-'a']++;
        }
         for(int i=0;i<t.length();i++) {
            if(arr[t.charAt(i)-'a'] > 0) {
            arr[t.charAt(i)-'a']--;
            } else {
                ch=t.charAt(i);
            }
         }
         return ch;
        
    }
}