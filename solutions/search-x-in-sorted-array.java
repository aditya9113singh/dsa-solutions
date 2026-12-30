// search-x-in-sorted-array
// https://takeuforward.org/plus/dsa/problems/search-x-in-sorted-array
// Status: Accepted | Time: 0.601s | Memory: 104.82 KiB

class Solution {
    public int search(int[] nums, int target) {
       int low=0;
       int high=nums.length-1;
       while(low<=high){
        int mid=low+(high-low)/2;
        if(nums[mid]==target)return mid;
        else if(nums[mid]<target)low=mid+1;
        else high=mid-1;
       }
       return -1;
    }
}
