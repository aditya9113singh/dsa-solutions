// sort-an-array-of-0's-1's-and-2's
// https://takeuforward.org/plus/dsa/problems/sort-an-array-of-0's-1's-and-2's
// Status: Accepted | Time: 1.288s | Memory: 109.16 KiB

class Solution {
    public void swap(int i, int j, int []n){
        int temp=n[i];
        n[i]=n[j];
        n[j]=temp;
    }
    public void sortZeroOneTwo(int[] nums) {
        int ze=-1;
        int ts=nums.length;
        int i=0;
        while(i<ts){
            if(nums[i]==0){
                ze++;
                swap(i,ze, nums);
                i++;
            }
            else if(nums[i]==1){
                i++;
                continue;
            }
            else{
                ts--;
                swap(i,ts, nums);
            }
        }
    }
}
