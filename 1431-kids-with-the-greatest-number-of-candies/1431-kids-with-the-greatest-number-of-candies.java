class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean>ans=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        int n=candies.length;
        for(int i=0;i<n;i++){
          max=Math.max(max,candies[i]);
        }
        for(int i=0;i<n;i++){
           int total=candies[i]+extraCandies;
           if(total<max){
            ans.add(false);
           }else {
            ans.add(true);
           }

        }
       return ans; }
}