class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int maxf=0;
        int maxlen=0;
        int left=0;
        int right=0;
        HashMap<Character,Integer>map=new HashMap<>();
        while(right<n){
            char r=s.charAt(right);
            map.put(r,map.getOrDefault(r,0)+1);
            maxf=Math.max(maxf,map.get(r));
            while((right-left+1)-maxf>k){
                char l=s.charAt(left);
                map.put(l,map.getOrDefault(l,0)-1);
                left++;
            }
            maxlen=Math.max(maxlen,(right-left+1));
            right++;
        }
        return maxlen;
    }
}