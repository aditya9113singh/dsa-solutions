// kadane's-algorithm
// https://takeuforward.org/plus/dsa/problems/kadane's-algorithm
// Status: Accepted | Time: 0.792s | Memory: 105.50 KiB

class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            max=Math.max(sum,max);
            if(sum<0)sum=0;
        }
        return max;
    }
}
