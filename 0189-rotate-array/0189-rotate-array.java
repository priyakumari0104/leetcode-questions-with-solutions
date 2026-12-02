class Solution {
    public static void roll(int nums[],int start,int end){
        if(start>end){
            return ;
        }
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
    public void rotate(int[] nums, int k) {
         int n=nums.length;
         k=k%n;
         roll(nums,0,n-1);
         roll(nums,0,k-1);
         roll(nums,k,n-1);
    }
}