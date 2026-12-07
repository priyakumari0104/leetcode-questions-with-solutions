class Solution {
    public void change(int left,int right,int nums[]){
        if(left>right){
            return;
        }
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
        return;
    }
    public void rotate(int[] nums, int k) {
        k=k%nums.length;
        int n=nums.length;
        change(0,n-1,nums);
        change(0,k-1,nums);
        change(k,n-1,nums);
    }
}