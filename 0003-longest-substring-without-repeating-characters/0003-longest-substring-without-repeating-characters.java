class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int left=0;
        int  right=0;
        int len=0;
        HashMap<Character,Integer>map=new HashMap<>();
    while(right<n){
        char ch=s.charAt(right);
        map.put(ch,map.getOrDefault(ch,0)+1);
        if(map.get(ch)>1){
            while(map.get(ch)>1){
                char le=s.charAt(left);
                map.put(le,map.getOrDefault(le,0)-1);
                left++;
            }
        }
        len=Math.max(len,right-left+1);
        right++;
    }
    return len;
    }
}