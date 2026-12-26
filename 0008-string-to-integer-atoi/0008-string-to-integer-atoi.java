class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        int n=s.length();
        if(n==0){
            return 0;
        }
        long nums=0;
        int sign=1;
        int i=0;
        if(s.charAt(i)=='-'||s.charAt(i)=='+'){
            if(s.charAt(i)=='-'){
                sign=-1;
            }else{
                sign=1;
            }
            i++;
        }
        while(i<n&&Character.isDigit(s.charAt(i))){
            nums=nums*10+(s.charAt(i)-'0');
            if(sign==1&&nums>Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            if(sign==-1&& nums>Integer.MAX_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;
        }
     return (int)nums*sign;

    }
}