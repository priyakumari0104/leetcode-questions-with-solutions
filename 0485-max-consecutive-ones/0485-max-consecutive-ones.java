class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int  max=0;
        int sum=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                max++;
                sum=Math.max(sum,max);
                }
            else{
                max=0;
            }
        }
        return sum;
    }
}