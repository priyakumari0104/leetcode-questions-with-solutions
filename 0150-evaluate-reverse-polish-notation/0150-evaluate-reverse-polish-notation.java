class Solution {
    public static int find(String op,int a,int b){
        switch(op){
            case "+":
            return a+b;
            case "-":
            return a-b;
            case "*":
            return a*b;
            case "/":
            return a/b;
        }
        return 0;
    }
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<n;i++){
            String ch=tokens[i];
            if(!ch.equals("+")&&!ch.equals("-")&&!ch.equals("*")&&!ch.equals("/")){
                st.push(Integer.parseInt(ch));
            }else{
                int left=st.pop();
                int right=st.pop();
                int res=find(ch,right,left);
                st.push(res);
            }
        }
        return st.pop();
    }
}