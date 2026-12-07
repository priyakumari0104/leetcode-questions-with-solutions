class Solution {
    public int maximumWealth(int[][] nums) {
        int n=nums.length;
        int m=nums[0].length;
int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=0;j<m;j++){
                sum+=nums[i][j];
            }
            max=Math.max(sum,max);
        }
        return max;
    }
}