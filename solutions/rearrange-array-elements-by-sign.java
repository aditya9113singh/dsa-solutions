// rearrange-array-elements-by-sign
// https://takeuforward.org/plus/dsa/problems/rearrange-array-elements-by-sign
// Status: Accepted | Time: 1.411s | Memory: 106.55 KiB

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int a[]= new int[nums.length];
        int pos=0, neg=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                a[pos]=nums[i];
                pos+=2;
            }
            else{
                a[neg]=nums[i];
                neg+=2;
            }
        }
        return a;
    }
}
