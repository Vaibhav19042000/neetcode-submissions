class MinStack {


    private Stack<Pair> st;
    private int min;
    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.push(new Pair(val,val));
        }
        else{
            st.push(new Pair(val,Math.min(st.peek().getMin(),val)));
        }
        
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
      return  st.peek().getVal();
    }
    
    public int getMin() {
        return st.peek().getMin();
    }

    class Pair{
        int val;
        int min;

        public Pair(int val,int min){
            this.val = val;
            this.min = min;
        }

        public int getMin(){
            return this.min;
        }

        public int getVal(){
            return this.val;
        }
    }
}
