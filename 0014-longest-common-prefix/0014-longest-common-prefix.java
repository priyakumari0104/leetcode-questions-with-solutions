class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String str=strs[0];
        String str1=strs[strs.length-1];
        int idx=0;
        while(idx<str.length()){
                if(str.charAt(idx)==str1.charAt(idx)){
                    idx++;
                }else{
                    break;
                }
        }
        if(idx==0){
            return "";
        }else{
            return str.substring(0,idx);
        }
    }
}