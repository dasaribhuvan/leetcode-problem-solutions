class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        int d=0;
        for(String c: tokens) {
            if(!c.equals("+") && !c.equals("-") && !c.equals("*") && !c.equals("/")) {
                d=Integer.parseInt(c);
                st.push(d);
            }
            else {
                int a=st.pop();
                int b=st.pop();
                int e=0;
                if (c.equals("+")) {
                    e = a + b;
                }
                else if (c.equals("-")) {
                    e = b-a;
                }
                else if (c.equals("*")) {
                    e = a * b;
                }
                else if (c.equals("/")) {
                    e = b / a;
                }
                st.push(e);
            
        }
    }
    return st.peek();
}
}