class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Pair> st = new Stack<>();

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && temperatures[i] > st.peek().getVal()) {
                ans[st.peek().getIn()] = i - st.peek().getIn();
                st.pop();
            }
            st.push(new Pair(i, temperatures[i]));
        }

        return ans;
    }

    class Pair {
        int in;
        int val;

        public Pair(int in, int val) {
            this.in = in;
            this.val = val;
        }

        public int getIn() {
            return this.in;
        }

        public int getVal() {
            return this.val;
        }
    }
}
