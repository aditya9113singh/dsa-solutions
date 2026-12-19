// pascals-triangle-i
// https://takeuforward.org/plus/dsa/problems/pascals-triangle-i
// Status: Accepted | Time: 0.857s | Memory: 113.69 KiB

class Solution {
    public int f(int i, int j, int dp[][]){
    if (j < 1 || j > i) return 0;
        if(j==1)return dp[i][j]=1;
        else if (i==j)return dp[i][j]=1;
        if (dp[i][j] != -1) return dp[i][j];
        return dp[i][j]=f(i-1,j-1,dp)+f(i-1,j,dp);
    }
    public int pascalTriangleI(int r, int c) {
        int sum=0;
        int dp[][]=new int[r+1][c+1];
        for (int[] row : dp) {
        java.util.Arrays.fill(row, -1);
    }
        return f(r,c,dp);
    }
}
