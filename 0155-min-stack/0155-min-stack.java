class MinStack {
    Stack<Integer> mainSt, minSt;

    public MinStack() {
        mainSt = new Stack<>();
        minSt = new Stack<>();
    }

    public void push(int value) {
        mainSt.push(value);

        if (minSt.isEmpty() || value <= minSt.peek()) {
            minSt.push(value);
        }
    }

    public void pop() {
        int r = mainSt.pop();
        if (r == minSt.peek()) {
            minSt.pop();
        }
    }

    public int top() {
        return mainSt.peek();
    }

    public int getMin() {
        return minSt.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */