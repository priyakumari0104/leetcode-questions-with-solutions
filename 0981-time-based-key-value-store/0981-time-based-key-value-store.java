class TimeMap {
 class Pair{
    String value;
    int time;
    Pair(String value,int time){
        this.value=value;
        this.time=time;
    }
 }
 HashMap<String,ArrayList<Pair>> map;
    public TimeMap() {
       map=new HashMap<>(); 
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key,new ArrayList<>());
        }
        map.get(key).add(new Pair(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        ArrayList<Pair>arr=map.get(key);
        int start=0;
        int end=arr.size()-1;
        String ans="";
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr.get(mid).time<=timestamp){
                ans=arr.get(mid).value;
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return  ans;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */