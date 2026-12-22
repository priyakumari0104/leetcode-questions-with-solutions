class Solution {
    public void change(int start,int end,int nums[]){
        if(start>end){
            return;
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
         change(0,n-1,nums);
         change(0,k-1,nums);
         change(k,n-1,nums);
    }
}