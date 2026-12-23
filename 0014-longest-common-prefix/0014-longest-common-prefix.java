class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        Arrays.sort(strs);
        String str1=strs[0];
        String strs2=strs[strs.length-1];
        int idx=0;
        while(idx<str1.length()&&idx<strs2.length()){
            if(str1.charAt(idx)==strs2.charAt(idx)){
                idx++;
            }else{
                break;
            }
        }
        if(idx==0){
            return "";
        }else{
            return str1.substring(0,idx);
        }
    }
}