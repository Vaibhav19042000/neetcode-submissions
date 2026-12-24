class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        int i = 0;
        while(i < n){
            char temp = s.charAt(i);
            if(temp == '(' || temp == '{' || temp == '['){
                st.push(temp);
            }
            else{
                if(st.isEmpty()) return false;

                char t = st.pop();

                if(temp == ')' && t != '(') return false;

                if(temp == '}' && t != '{') return false;

                if(temp == ']' && t != '[') return false;
            } 
            i++;
        }

        return st.isEmpty();
    }
}
