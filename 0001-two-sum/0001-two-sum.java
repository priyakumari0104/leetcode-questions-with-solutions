class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<n;i++){
            int rem=target-nums[i];
            if(map.containsKey(rem)){
                int idx=map.get(rem);
                if(idx!=i){
                    return new int[]{idx,i};
                }
            }
        }
        return new int[]{-1,-1};
    }
}