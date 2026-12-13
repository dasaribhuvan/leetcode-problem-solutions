class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder str=new StringBuilder();
    
    for(char ch : s.toCharArray()) {
        if(ch != '*') {
            st.push(ch);
        } else {
            st.pop();
        }
    }
    for(char ch:st) {
        str.append(ch);
    }
    return str.toString();
    }
}