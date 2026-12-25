class MyStack {
    Queue<Integer> q;
    int t;
    public MyStack() {
        q = new LinkedList<>();
        t =-1;
    }
    
    public void push(int x) {
        t =x;
        q.offer(x);
    }
    
    public int pop() {
        int  k = q.size()-1;
        while(k>0){
            if(k == 1) t = q.element();
            q.add(q.remove());
            k--;
            
        }
        return q.poll();
    }
    
    public int top() {
        return t;
    }
    
    public boolean empty() {
        return q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */