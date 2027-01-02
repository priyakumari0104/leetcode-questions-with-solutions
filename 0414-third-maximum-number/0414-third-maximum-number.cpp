class Solution {
public:
    int thirdMax(vector<int>& nums) {
        set<int>st;
        for(int i=0;i<nums.size();i++){
            st.insert(nums[i]);
        }
        int firstmax=INT_MIN;
        int secmax=INT_MIN;
        int thirdmax=INT_MIN;
        for(int num:st){
            if(num>firstmax){
                thirdmax=secmax;
                secmax=firstmax;
                firstmax=num;
            }else if(num>secmax&&num<firstmax){
               thirdmax=secmax;
               secmax=num;
            }else if(num>thirdmax&&num<secmax){
                thirdmax=num;
            }
        }
        if(st.size()<3){
            return firstmax;
        }
        return thirdmax;
    }
};