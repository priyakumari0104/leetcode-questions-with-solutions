class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<n;i++){
            int rem=target-nums[i];
            
            if(map.containsKey(rem)){
                int val=map.get(rem);
                if(val!=i){
                return new int[]{val,i};}
            }
        }
        return new int[]{-1,-1};
    }
}