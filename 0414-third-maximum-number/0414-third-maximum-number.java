class Solution {
    public int thirdMax(int[] nums) {
        HashSet<Integer>st=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            st.add(nums[i]);
        }
        int firstmax=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
        int thirdmax=Integer.MIN_VALUE;
        
        for(int num:st){
            if(num>firstmax){
                thirdmax=secmax;
                secmax=firstmax;
                firstmax=num;
                
            }
             else if(num>secmax&&num<firstmax){
                thirdmax=secmax;
                secmax=num;
                
            }
           else  if(num>thirdmax&&num<secmax){
                thirdmax=num;
            }
        }
        if(st.size()<3){
            return firstmax;
        }
        return thirdmax;
    }
}