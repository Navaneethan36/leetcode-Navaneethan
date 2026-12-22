// Last updated: 12/22/2026, 2:05:00 PM
1class MyStack {
2     Queue<Integer> q= new LinkedList<>();
3    public MyStack() {
4        
5    }
6    
7    public void push(int x) {
8     q.add(x);
9
10     for(int i=0;i<q.size()-1;i++){
11        q.add(q.remove());        
12    }
13    }
14    
15    public int pop() {
16        return q.remove();
17       
18    }
19    
20    public int top() {
21        return q.peek();
22    }
23    
24    public boolean empty() {
25       return q.isEmpty(); 
26    }
27}
28
29/**
30 * Your MyStack object will be instantiated and called as such:
31 * MyStack obj = new MyStack();
32 * obj.push(x);
33 * int param_2 = obj.pop();
34 * int param_3 = obj.top();
35 * boolean param_4 = obj.empty();
36 */