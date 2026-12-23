class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        List<List<String>> list=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            String s=strs[i];
            char ch[]=s.toCharArray();
            Arrays.sort(ch);
            String st=new String(ch);
            if(!map.containsKey(st)){
                map.put(st,new ArrayList<>());
            }
           map.get(st).add(s);
        }
        for(String key:map.keySet()){
            list.add(map.get(key));
        }
        return list;
    }
}