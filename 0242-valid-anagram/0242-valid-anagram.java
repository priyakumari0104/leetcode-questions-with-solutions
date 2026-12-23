class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n!=m){
            return false;
        }
        int arr1[]=new int[26];
        for(int i=0;i<n;i++){
            int val=(int)s.charAt(i)-'a';
            arr1[val]++;
        }
        for(int i=0;i<n;i++){
            int val=(int)t.charAt(i)-'a';
            arr1[val]--;
        }
        for(int i=0;i<26;i++){
            if(arr1[i]!=0){
                return false;
            }
        }
        return true;
    }
}