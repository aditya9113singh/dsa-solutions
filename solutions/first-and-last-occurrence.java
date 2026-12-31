// first-and-last-occurrence
// https://takeuforward.org/plus/dsa/problems/first-and-last-occurrence
// Status: Accepted | Time: 0.334s | Memory: 65.61 KiB

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f=-1;
        int l=-1;
        for(int i=0;i<nums.length;i++){
            if(f==-1&&nums[i]==target)f=i;
            if(f!=-1&&nums[i]==target)l=i;
        }
        int res[]={f,l};
        return res;
    }
}
