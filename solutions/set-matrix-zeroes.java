// set-matrix-zeroes
// https://takeuforward.org/plus/dsa/problems/set-matrix-zeroes
// Status: Accepted | Time: 2.371s | Memory: 199.96 KiB

class Solution {
    public void setZeroes(int[][] matrix) {
        int col0 = 1; // Tracks if the 0th column needs to be zeroed
        int rows = matrix.length;
        int cols = matrix[0].length;

        // 1. Mark the first row and first column using 0
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0; // Mark row i
                    if (j == 0) {
                        col0 = 0;     // Mark column 0 separately
                    } else {
                        matrix[0][j] = 0; // Mark column j
                    }
                }
            }
        }

        // 2. Zero out inner cells (from bottom-right to avoid overwriting markers)
        for (int i = rows - 1; i > 0; i--) {
            for (int j = cols - 1; j > 0; j--) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // 3. Zero out the first row if matrix[0][0] was marked
        if (matrix[0][0] == 0) {
            for (int j = 0; j < cols; j++) {
                matrix[0][j] = 0;
            }
        }

        // 4. Zero out the first column if col0 was marked
        if (col0 == 0) {
            for (int i = 0; i < rows; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}
