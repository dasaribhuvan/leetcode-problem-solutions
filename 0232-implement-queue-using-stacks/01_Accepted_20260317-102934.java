import java.util.Stack;

class MyQueue {
    private Stack<Integer> stin;
    private Stack<Integer> stout;

    public MyQueue() {
        stin = new Stack<>();
        stout = new Stack<>();
    }
    
    public void push(int x) {
        stin.push(x);
    }
    
    public int pop() {
        shiftStacks();
        return stout.pop();
    }
    
    public int peek() {
        shiftStacks();
        return stout.peek();
    }
    
    public boolean empty() {
        return stin.isEmpty() && stout.isEmpty();
    }
    
    private void shiftStacks() {
        if (stout.isEmpty()) {
            while (!stin.isEmpty()) {
                stout.push(stin.pop());
            }
        }
    }
}