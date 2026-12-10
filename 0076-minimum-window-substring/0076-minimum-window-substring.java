class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(m>n){
            return "";
        }
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<m;i++){
            map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);
        }
        int left=0;
        int right=0;
        int start=0;
        int end=0;
        int minlen=Integer.MAX_VALUE;
        while(right<n){
            if(map.containsKey(s.charAt(right))){
                if(map.get(s.charAt(right))>0){
                m--;}
                map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)-1);
            }
            while(m==0){
                if(minlen>right-left+1){
                    minlen=right-left+1;
                    start=left;
                    end=right;
                }
                char ch=s.charAt(left);
                if(map.containsKey(ch)){
                    if(map.get(ch)>=0){
                        m++;
                    }
                    map.put(ch,map.getOrDefault(ch,0)+1);
                }
                left++;
            }
            right++;
        }
        if(minlen==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+minlen);
    }
}