class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int max=0;
        int left=0;
        int right=n-1;
        while(left<right){
            int width=right-left;
            if(height[left]>height[right]){
                int area=height[right]*width;
                max=Math.max(max,area);
                right--;
            }else{
                int area=height[left]*width;
                max=Math.max(max,area);
                left++;
            }
            
        }
        return max;
    }
}