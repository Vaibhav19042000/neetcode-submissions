class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int max = 0;
       // Stack<Integer> st = new Stack<>();
       Deque<Integer> st = new ArrayDeque<>();

        for(int i = 0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                int temp = st.pop();
                int nse = i;
                int prev = st.isEmpty() ? -1 : st.peek();
                max = Math.max(max,( (heights[temp])* (nse - prev-1)));
            }
            st.push(i);
        }

        while(!st.isEmpty()){
                int temp = st.pop();
                int nse = n;
                int prev = st.isEmpty() ? -1 : st.peek();
                max = Math.max(max,( (heights[temp])* (nse - prev-1)));
        }
        return max;
    }
}
