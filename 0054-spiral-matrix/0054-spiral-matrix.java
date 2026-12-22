class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();

        int n = matrix.length;
        int m = matrix[0].length;

        int frow = 0;
        int fcol = 0;
        int lrow = n - 1;
        int lcol = m - 1;

        while(fcol <= lcol && frow <= lrow){

            // Left to right
            for(int i = fcol; i <= lcol; i++){
                ans.add(matrix[frow][i]);
            }
            frow++;

            // Top to bottom
            for(int j = frow; j <= lrow; j++){
                ans.add(matrix[j][lcol]);
            }
            lcol--;

            // Right to left
            if(frow <= lrow){
                for(int i = lcol; i >= fcol; i--){
                    ans.add(matrix[lrow][i]);
                }
                lrow--;
            }

            // Bottom to top
            if(fcol <= lcol){
                for(int j = lrow; j >= frow; j--){
                    ans.add(matrix[j][fcol]);
                }
                fcol++;
            }
        }

        return ans;
    }
}