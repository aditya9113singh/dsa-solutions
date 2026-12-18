// print-the-matrix-in-spiral-manner
// https://takeuforward.org/plus/dsa/problems/print-the-matrix-in-spiral-manner
// Status: Accepted | Time: 0.661s | Memory: 66.03 KiB

import java.util.*;
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int row1=0,col1=0,rown=matrix.length-1,coln=matrix[0].length-1;
        ArrayList<Integer> l =new ArrayList<>();
        while(row1<=rown&&col1<=coln){
        for(int j=col1;j<=coln;j++){
            l.add(matrix[row1][j]);
        }
        row1++;
        for(int i=row1;i<=rown;i++){
            l.add(matrix[i][coln]);
        }
        coln--;
        //if a matrix is only one row
        if(row1<=rown){ 
        for(int j=coln;j>=col1;j--){
            l.add(matrix[rown][j]);
        }
        rown--;
        }
        // if the matrix is only one column
        if(col1<=coln){
        for(int i=rown;i>=row1;i--){
            l.add(matrix[i][col1]);
        }
        col1++;
        }
        }
        return l;
    }
}
