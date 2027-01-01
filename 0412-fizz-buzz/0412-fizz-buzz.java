class Solution {
    public List<String> fizzBuzz(int n) {
        String ans[]=new String[n];
        for(int i=0;i<n;i++){
            ans[i]=String.valueOf(i+1);
            if((i+1)%3==0){
                ans[i]="Fizz";
            }
            if((i+1)%5==0){
                ans[i]="Buzz";
            } 
            if((i+1)%3==0&&(i+1)%5==0){
                ans[i]="FizzBuzz";
            }
        }
        List<String>st=new ArrayList<>();
        for(int i=0;i<ans.length;i++){
            st.add(ans[i]);
        }
        return st;
    }
}