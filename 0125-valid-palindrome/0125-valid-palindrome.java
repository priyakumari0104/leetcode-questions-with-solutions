class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder st=new StringBuilder();
        s=s.toLowerCase();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int val= (int)ch;
            if(val>=97&&val<=122||ch>='0'&&ch<='9'){
                st.append(ch);
            }
        }
        int left=0;
        int right=st.length()-1;
        while(left<right){
           if(st.charAt(left)!=st.charAt(right)){
            return false;
           }
           left++;
           right--;
        }
        return true;
    }
}