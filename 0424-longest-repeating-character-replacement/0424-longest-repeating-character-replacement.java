class Solution {
    public int characterReplacement(String s, int k) {
        int maxf=0;
        int left=0;
        int right=0;
        int maxlen=0;
        HashMap<Character,Integer>map=new HashMap<>();
        int n=s.length();
        while(right<n){
          char ch=s.charAt(right);
          map.put(ch,map.getOrDefault(ch,0)+1);
          maxf=Math.max(maxf,map.get(ch));
          while((right-left+1)-maxf>k){
            char le=s.charAt(left);
            map.put(le,map.getOrDefault(le,0)-1);
            left++;
          }
          maxlen=Math.max(maxlen,(right-left+1));
          right++;
        }
return maxlen;
    }
}