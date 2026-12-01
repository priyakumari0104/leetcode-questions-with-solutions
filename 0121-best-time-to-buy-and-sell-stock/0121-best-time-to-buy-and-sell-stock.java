class Solution {
    public int maxProfit(int[] nums) {
        int n=nums.length;
        int low=nums[0];
        int profit=0;
        for(int i=1;i<n;i++){
          low=Math.min(low,nums[i]);
          profit=Math.max(profit,nums[i]-low);
        }
        return profit;
    }
}