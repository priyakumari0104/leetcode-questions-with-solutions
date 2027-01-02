class Solution {
    public int compress(char[] chars) {
        int count=1;
        int idx=0;
        for(int i=1;i<chars.length;i++){
            if(chars[i]==chars[i-1]){
                count++;
            }else{
                chars[idx++]=chars[i-1];
                if(count>1){
                    String s=String.valueOf(count);
                    for(char ch:s.toCharArray()){
                    chars[idx++]=ch;
                }
                }
                count=1;
            }
        }
        chars[idx++]=chars[chars.length-1];
        if(count>1){
            String s=String.valueOf(count);
            for(char ch:s.toCharArray()){
                chars[idx++]=ch;
            }
        }
        return idx;
    }
}
