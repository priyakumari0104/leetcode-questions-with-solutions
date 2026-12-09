class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer>list=new ArrayList<>();
        int n=matrix.length;
        int m=matrix[0].length;
        int srow=0;
        int erow=n-1;
        int scol=0;
        int ecol=m-1;
        while(srow<=erow && scol<=ecol){
            // toprow
            for(int i=scol;i<=ecol;i++){
                list.add(matrix[srow][i]);
            }
            srow++;
            // right col
            for(int j=srow;j<=erow;j++){
                list.add(matrix[j][ecol]);
            }
            ecol--;
            // bottomrow;
            if(srow<=erow){
            for(int i=ecol;i>=scol;i--){
                list.add(matrix[erow][i]);
            }
              erow--;
            }
           
            //left col
            if(scol<=ecol){
            for(int j=erow;j>=srow;j--){
                list.add(matrix[j][scol]);
            }
            scol++;
            }
        }
        return list;
    }
}