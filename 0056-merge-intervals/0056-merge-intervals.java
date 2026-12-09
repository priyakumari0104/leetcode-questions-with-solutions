class Solution {
    class Pair{
        int first;
        int sec;
        Pair(int first,int sec){
            this.first=first;
            this.sec=sec;
        }
    }
    public int[][] merge(int[][] intervals) {
        List<Pair>list=new ArrayList<>();
        int n=intervals.length;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int start=intervals[0][0];
        int end=intervals[0][1];
        for(int i=1;i<n;i++){
           int st2=intervals[i][0];
           int end2=intervals[i][1];
           if(st2<=end){
            end=Math.max(end,end2);
           }else{
        
            list.add(new Pair(start,end));
            start=st2;
            end=end2;
           }
        }
        list.add(new Pair(start,end));
        int x=list.size();
        int ans[][]=new int[x][2];
        for(int i=0;i<x;i++){
            ans[i][0]=list.get(i).first;
            ans[i][1]=list.get(i).sec;
        }
        return ans;
    }
}