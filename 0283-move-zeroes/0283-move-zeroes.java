class Solution {
    public void moveZeroes(int[] nums) {
      int n=nums.length;
      int slow=0;
      int fast=0;
      while(fast<n){
        if(nums[fast]!=0){
            int temp=nums[fast];
            nums[fast]=nums[slow];
            nums[slow]=temp;
            slow++;
        }
        fast++;
      }  
    }
}