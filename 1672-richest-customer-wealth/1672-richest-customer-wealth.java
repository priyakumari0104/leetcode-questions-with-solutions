class Solution {
    public int maximumWealth(int[][] nums) {
        int m=nums.length;
        int n=nums[0].length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<m;i++){
            int wealth=0;
            for(int j=0;j<n;j++){
                wealth=wealth+nums[i][j];
            }
            max=Math.max(max,wealth);
        }
        return max;
    }
}