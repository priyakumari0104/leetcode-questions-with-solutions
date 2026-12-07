class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        int leftmax=1;
        for(int i=0;i<n;i++){
            ans[i]=leftmax;
            leftmax=nums[i]*leftmax;
        }
        leftmax=1;
        for(int i=n-1;i>=0;i--){
            ans[i]=leftmax*ans[i];
            leftmax=leftmax*nums[i];
        }
        return ans;
    }
}