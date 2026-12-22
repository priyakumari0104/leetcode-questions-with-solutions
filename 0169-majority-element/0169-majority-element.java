class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int ele=-1;
        int count=0;
        for(int i=0;i<n;i++){
            if(count==0){
                ele=nums[i];
                count++;
            }else if(ele==nums[i]){
                count++;
            }else{
                count--;
            }
        }
        count=0;
        for(int i=0;i<n;i++){
            if(nums[i]==ele){
                count++;
            }
        }
        if(count>=n/2){
            return ele;
        }else{
            return -1;
        }
    }
}