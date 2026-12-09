class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n=nums.length;
        int closest=0;
        int diff=Integer.MAX_VALUE;
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++){
            int left=i+1;
            int right=n-1;
            while(left<right){
                int sum=nums[i]+nums[left]+nums[right];
                if(sum==target){
                    return sum;
                }
                if(Math.abs(sum-target)<diff){
                    diff=Math.abs(sum-target);
                    closest=sum;
                }
                if(sum>target){
                    right--;
                }else{
                    left++;
                }
            }
        }
        return closest;
    }
}