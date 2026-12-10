class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n=temp.length;
        if(n==0){
            return new int[]{0};
        }
        Stack<Integer>st=new Stack<>();
        st.push(n-1);
        int ans[]=new int[n];
        ans[n-1]=0;
        for(int i=n-2;i>=0;i--){
          int val=temp[i];
          while(st.size()!=0&&val>=temp[st.peek()]){
            st.pop();
          }
          if(st.size()==0){
            ans[i]=0;
            st.push(i);
          }else{
            ans[i]=st.peek()-i;
            st.push(i);
          }
        }
        return ans;
    }
}