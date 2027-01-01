class Solution {
public:
    vector<string> fizzBuzz(int n) {
        vector<string>st;
        for(int i=0;i<n;i++){
            
            
            
            if((i+1)%3==0&&(i+1)%5==0){
                st.push_back("FizzBuzz");
            }else if((i+1)%5==0){
                st.push_back("Buzz");
            }else if((i+1)%3==0){
                st.push_back("Fizz");
            }else{
                st.push_back(to_string(i+1));
            }
        }
        return st;
    }
};