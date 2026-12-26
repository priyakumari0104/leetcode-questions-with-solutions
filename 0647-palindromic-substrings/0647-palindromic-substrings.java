class Solution {
    public static int expand(String s,int left,int right){
        int count=0;
        while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
            left--;
            right++;
            count++;
        }
        return count;
    }
    public int countSubstrings(String s) {
        int max=0;
        int n=s.length();
        for(int i=0;i<n;i++){
           int len1=expand(s,i,i);
           int len2=expand(s,i,i+1);
           max+=len1+len2;
        }
        return max;
    }
}