// pascals-triangle-ii
// https://takeuforward.org/plus/dsa/problems/pascals-triangle-ii
// Status: Accepted | Time: 0.207s | Memory: 58.93 KiB

class Solution {
    public int[] pascalTriangleII(int r) {
        int a[]=new int[r];
        for(int i=0;i<r;i++){
            if(i==0)a[i]=1;
            else{
                a[i]=a[i-1]*(r-i)/i;
            }
        }
        return a;
    }
}
