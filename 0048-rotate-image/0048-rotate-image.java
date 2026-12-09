class Solution {
    public void rotate(int[][] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int temp=nums[i][j];
                nums[i][j]=nums[j][i];
                nums[j][i]=temp;
            }
        }
        int startrow=0;
        int endrow=n-1;
        for(int i=0;i<n;i++){
            while(startrow<endrow){
                int temp=nums[i][startrow];
                nums[i][startrow]=nums[i][endrow];
                nums[i][endrow]=temp;
                startrow++;
                endrow--;
            }
            startrow=0;
            endrow=n-1;
        }
    }
}