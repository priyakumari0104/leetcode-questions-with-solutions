class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int slow=0;
        int fast=1;
        while(fast<n){
            if(nums[fast]!=nums[slow]){
                nums[slow+1]=nums[fast];
                slow++;
            }
            fast++;
        }
        return slow+1;
    }
}