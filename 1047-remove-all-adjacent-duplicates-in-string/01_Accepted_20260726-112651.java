class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st1=new Stack<>();
        StringBuilder str=new StringBuilder();
        for(char ch : s.toCharArray()) {
            if(!st1.empty() && st1.peek()==ch) {
            st1.pop();
            }
        else {
            st1.push(ch);
        }
        }
        for(char ch:st1) {
            str.append(ch);
        }
        return str.toString();
    }
    }
