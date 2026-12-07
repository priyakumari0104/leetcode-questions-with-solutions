class Solution {
    public int[] twoSum(int[] nums, int target) {

        int n=nums.length;
        
        int temp[][]=new int[n][2];
        for(int i=0;i<n;i++){
            temp[i][0]=nums[i];
            temp[i][1]=i;
        }
        Arrays.sort(temp,(a,b)->Integer.compare(a[0],b[0]));
        int left=0;
        int right=n-1;
        while(left<right){
            int sum=temp[left][0]+temp[right][0];
            if(sum==target){
                return new int[]{temp[left][1],temp[right][1]};
            }
            if(sum>target){
                right--;
            }else{
                left++;
            }
        }
        return new int[]{-1,-1};
    }
}