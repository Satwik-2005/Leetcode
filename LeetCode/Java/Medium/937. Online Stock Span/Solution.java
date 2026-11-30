class StockSpanner {

    static class Pair {
        int value; 
        int index;

        public Pair(int value, int index) {
            this.value = value;
            this.index = index;
        }
    }

    Stack<Pair> stack;
    int idx;

    public StockSpanner() {
        stack = new Stack<>();
        idx = -1;
    }
    
    public int next(int price) {
        idx += 1;

        while(!stack.isEmpty()  &&  stack.peek().value <= price)
            stack.pop();

        int ans = idx - (stack.isEmpty() ? -1 : stack.peek().index);

        stack.push(new Pair(price, idx));

        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */