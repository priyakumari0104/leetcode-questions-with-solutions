class Solution {
    public int findval(int a,int  b,String c){
       switch(c){
        case"+":
        return a+b;
        case "-":
        return a-b;
        case "/":
        return a/b;
        case "*":
        return a*b;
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
            }else {
                int right=st.pop();
                int left=st.pop();
                int res=findval(left,right,ch);
                st.push(res);
            }
        }
        return st.pop();
    }
}