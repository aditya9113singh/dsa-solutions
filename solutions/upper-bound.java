// upper-bound
// https://takeuforward.org/plus/dsa/problems/upper-bound
// Status: Accepted | Time: 0.567s | Memory: 102.68 KiB

class Solution {
    public int upperBound(int[] nums, int x) {
        int low=0;
        int high=nums.length-1;
        int res=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==x){
                low=mid+1;
            }
            else if(nums[mid]<x){
                low=mid+1;
            }
            else{
                res=mid;
                high=mid-1;
            }
        }
        if(res!=-1)return res;
        return nums.length;
    }
}

