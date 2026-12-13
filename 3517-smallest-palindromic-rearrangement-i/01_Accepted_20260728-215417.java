class Solution {
    public String smallestPalindrome(String s) {
        
        int[] arr=new int[26];
        for(char ch:s.toCharArray()) {
            arr[ch-'a']++;
        } 
        char mid=' ';
        for(int i=0;i<26;i++) {
            if (arr[i]%2!=0) {
                mid=(char) ('a'+ i);
                break;
            }
        }
        StringBuilder st=new StringBuilder();
        for (int i=0;i<26;i++) {
            char ch=(char) ('a'+i);
            if(arr[i]==1) {
                continue;
            }
            else if(arr[i]%2 != 0) {
                st.append(String.valueOf(ch).repeat((arr[i]-1)/2));
            }else {
             st.append(String.valueOf(ch).repeat(arr[i]/2));
            }
        }
    
    StringBuilder st2=new StringBuilder(st);

    String right=st2.reverse().toString();
    String finaloutput=st.toString()+(mid == ' ' ? "" : mid)+right;
    return finaloutput;
    }
}