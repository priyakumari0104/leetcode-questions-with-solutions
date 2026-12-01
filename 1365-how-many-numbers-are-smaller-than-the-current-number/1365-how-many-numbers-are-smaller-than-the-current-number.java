class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int ans[]=new int[nums.length];
        int n=nums.length;
        for(int i=0;i<n;i++){
            int max=0;
            for(int j=0;j<n;j++){
                if(nums[j]<nums[i]){
                    max++;
                }
            }
            ans[i]=max;
        }
        return ans;
    }
}