class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        Arrays.sort(piles);
        int min=1;
        int max=piles[n-1];
        int ans=Integer.MAX_VALUE;
        while(min<=max){
            int mid=min+(max-min)/2;
            long temp=0;
            for(int i=0;i<n;i++){
                temp+=(piles[i]+(long)mid-1)/mid;
            }
            if(temp<=h){
                ans=Math.min(ans,mid);
                max=mid-1;
            }else{
                min=mid+1;
            }
        }
        return ans;
    }
}