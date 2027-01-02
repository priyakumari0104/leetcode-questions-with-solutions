class Solution {
public:
    int compress(vector<char>& chars) {
        int count=1;
        int idx=0;
        for(int i=1;i<chars.size();i++){
            if(chars[i]==chars[i-1]){
                count++;
            }else{
                chars[idx++]=chars[i-1];
                if(count>1){
                    string s=to_string(count);
                    for(char ch:s){
                        chars[idx++]=ch;
                    }
                }
                count=1;
            }
        }
        chars[idx++]=chars[chars.size()-1];
        if(count>1){
            string s=to_string(count);
            for(char c:s){
                chars[idx++]=c;
            }
        }
        return idx;
    }
};