class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Stack<Integer> st = new Stack<>();

        if(n == 1) return  Integer.parseInt(tokens[0]);

        for(int i = 0;i<n;i++){
            String temp = tokens[i];
              
             if("+".equals(temp)){
                  int a = st.pop();
                int b = st.pop();
                st.push(a+b);

            }
            else if("-".equals(temp)){
                  int a = st.pop();
                int b = st.pop();
                st.push(b-a);
            }
            else if("*".equals(temp)){
                  int a = st.pop();
                int b = st.pop();
                st.push(b*a);
            }
            else if("/".equals(temp)){
                  int a = st.pop();
                int b = st.pop();
                st.push(b/a);
            }
            else{
                st.push(Integer.parseInt(temp));
            }
                
           
        }

        return st.pop();
    }
}
