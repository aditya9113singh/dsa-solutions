// lower-bound-
// https://takeuforward.org/plus/dsa/problems/lower-bound-
// Status: Accepted | Time: 0.563s | Memory: 106.06 KiB

class Solution {
    public int lowerBound(int[] nums, int x) {
       int low=0;
       int high=nums.length-1;
       int res=-1;
       while(low<=high){
        int mid=low+(high-low)/2;
        if(nums[mid]==x){
            res=mid;
            high=mid-1;
        }
        else if(nums[mid]>x){
            res=mid;
            high=mid-1;
        }
        else{
            low=mid+1;
        }
       }
       if(res!=-1)return res;
       return nums.length;
     }
}

