class Solution {
    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        boolean firstr[]=new boolean[n];
        boolean firstc[]=new boolean[m];
        Arrays.fill(firstr,false);
        Arrays.fill(firstc,false);
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    firstr[i]=true;
                    firstc[j]=true;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(firstr[i]==true){
                for(int j=0;j<m;j++){
                    matrix[i][j]=0;
                }
            }
        }
        for(int j=0;j<m;j++){
            if(firstc[j]==true){
                for(int i=0;i<n;i++){
                    matrix[i][j]=0;
                }
            }
        }
    }
}