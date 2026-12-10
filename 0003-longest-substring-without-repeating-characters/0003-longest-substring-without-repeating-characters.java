class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int len=0;
        HashMap<Character,Integer>map=new HashMap<>();
        int left=0;
        int right=0;
        while(right<n){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            while(map.get(s.charAt(right))>1){
                map.put(s.charAt(left),map.getOrDefault(s.charAt(left),0)-1);
                left++;
            }
            len=Math.max(len,right-left+1);
            right++;
        }
        return len;
    }
}