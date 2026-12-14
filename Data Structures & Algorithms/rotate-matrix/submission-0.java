class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int[][] matrixA = new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrixA[j][n-1-i] = matrix[i][j];
            }
        }

        for(int i=n-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                matrix[i][j] = matrixA[i][j];
            }
        }
    }
}
