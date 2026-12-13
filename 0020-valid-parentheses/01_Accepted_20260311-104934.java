class Solution {
    public boolean isValid(String s) {
        char[] s1= s.toCharArray();
        Stack<Character> st=new Stack<>();
        for(char c : s1) {
            if (c == '(' || c == '{' || c=='[') {
                st.push(c);
            } else {
                if (st.isEmpty()) return false;
                char a = st.pop();
                if ((c==')' && a != '(') || (c=='}' && a!='{') || (c==']' && a!='[')) {
                    return false;
                }
            }
            }
            if (st.isEmpty()) {
            return true;
        }
        else {
            return false;
        }
        }
        

     }
