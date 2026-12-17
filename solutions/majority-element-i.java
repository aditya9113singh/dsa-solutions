// majority-element-i
// https://takeuforward.org/plus/dsa/problems/majority-element-i
// Status: Accepted | Time: 1.186s | Memory: 200.24 KiB

class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        int n=nums[0];
        for(int i=0;i<nums.length;i++){
            if(count==0){
                n=nums[i];
                count++;
            }
            else{
                if(nums[i]==n)count++;
                else count--;
            }
        }
        return n;
    }
}
