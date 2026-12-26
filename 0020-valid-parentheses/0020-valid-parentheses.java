class Solution {
    public static boolean check(char a, char b) {
        if (a == '{' && b == '}') {
            return true;
        } else if (a == '[' && b == ']') {
            return true;
        } else if (a == '(' && b == ')') {
            return true;
        }
        return false;
    }

    public boolean isValid(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (st.size() == 0) {
                if (ch == '{' || ch == '[' || ch == '(') {
                    st.push(ch);
                } else {
                    return false;
                }
            } else {
                if (ch == '{' || ch == '[' || ch == '(') {
                    st.push(ch);
                }else{
                    char top=st.peek();
                    if(check(top,ch)){
                        st.pop();
                    }else{
                        return false;
                    }
                }

            }

        }
        if (st.size() == 0) {
            return true;
        } else {
            return false;
        }
    }
}