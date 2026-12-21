// rotate-matrix-by-90-degrees
// https://takeuforward.org/plus/dsa/problems/rotate-matrix-by-90-degrees
// Status: Accepted | Time: 0.699s | Memory: 66.73 KiB

class Solution {
    public void rotateMatrix(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=i;j<matrix[0].length;j++){
                int temp= matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length/2;j++){
                int temp= matrix[i][j];
                matrix[i][j]=matrix[i][matrix[0].length-j-1];
                matrix[i][matrix[0].length-j-1]=temp;
            }
        }
    }
}
