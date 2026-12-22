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
        ArrayList<Pair>list=new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int start1=intervals[0][0];
        int end1=intervals[0][1];
        int n=intervals.length;
        for(int i=1;i<n;i++){
            int st2=intervals[i][0];
            int end2=intervals[i][1];
            if(st2<=end1){
                end1=Math.max(end1,end2);
            }else{
                Pair temp=new Pair(start1,end1);
                list.add(temp);
                start1=st2;
                end1=end2;
            }
        }
        list.add(new Pair(start1,end1));
      int ans[][]=new int[list.size()][2];
      int i=0;
      for( Pair p:list){
        ans[i][0]=p.first;
        ans[i][1]=p.sec;
        i++;
      }
      return ans;
    }
}