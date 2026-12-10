class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int maxf=0;
        int maxlen=0;
        int left=0;
        int right=0;
        HashMap<Character,Integer>map=new HashMap<>();
        while(right<n){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            maxf=Math.max(maxf,map.get(s.charAt(right)));
            while((right-left+1)-maxf>k){
                map.put(s.charAt(left),map.getOrDefault(s.charAt(left),0)-1);
                left++;
            }
            maxlen=Math.max(right-left+1,maxlen);
            right++;
        }
        return maxlen;
    }
}