class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n=speed.length;
        double cars[][]=new double[n][2];
        for(int i=0;i<n;i++){
            cars[i][0]=position[i];
            cars[i][1] = (double)(target-position[i])/speed[i];
        }
        Arrays.sort(cars,(a,b)->Double.compare(a[0],b[0]));
        Stack<Double> st=new Stack<>();
        for(int i=0;i<n;i++){
            st.push(cars[i][1]);
        }
        int fleet=0;
        double end=0;
        while(st.size()!=0){
          end=st.pop();
          while(st.size()!=0&&st.peek()<=end){
            st.pop();
          }
          fleet++;
        }
      return fleet;
    }
}