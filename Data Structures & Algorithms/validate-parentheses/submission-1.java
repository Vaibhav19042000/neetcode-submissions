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
            else if(temp == ')'){
                if(!st.isEmpty()){
                     char t =  st.pop();
               if(t != '(') return false;
                }
                else{
                return false;
                }
              
            }
            else if(temp == '}'){
                 if(!st.isEmpty()){
               char t =  st.pop();
               if(t != '{') return false;
                 }
                 else{
                    return false;
                 }
            }
            else{
                 if(!st.isEmpty()){
               char t =  st.pop();
               if(t != '[') return false;
                 }
                 else{
                    return false;
                 }
            }
            i++;
        }

        return st.isEmpty();
    }
}
