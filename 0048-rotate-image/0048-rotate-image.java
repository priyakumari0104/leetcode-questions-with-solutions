class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        int startrow=0;
        int endrow=n-1;
        for(int i=0;i<n;i++){
            while(startrow<endrow){
                int temp=matrix[i][startrow];
                matrix[i][startrow]=matrix[i][endrow];
                matrix[i][endrow]=temp;
                startrow++;
                endrow--;
            }
            startrow=0;
            endrow=n-1;
        }
    }
}