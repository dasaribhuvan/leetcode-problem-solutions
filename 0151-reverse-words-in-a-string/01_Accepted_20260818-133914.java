class Solution {
    public String reverseWords(String s) {
       String str=s.trim();
       String[] s1=str.split("\\s+");
        StringBuilder st=new StringBuilder();
        for(int i=s1.length-1;i>=0;i--) {
            st.append(s1[i]);
            st.append(" ");
        }
      return st.toString().trim();
    }
}