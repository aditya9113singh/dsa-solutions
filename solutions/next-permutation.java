// next-permutation
// https://takeuforward.org/plus/dsa/problems/next-permutation
// Status: Accepted | Time: 0.686s | Memory: 84.27 KiB

class Solution {
    public void nextPermutation(int[] nums) {
        int idx = -1;
        
        // 1. Find the first decreasing element from the right
        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i] > nums[i - 1]) {
                idx = i - 1;
                break;
            }
        }
        
        // 2. If no pivot is found, the array is in descending order; reverse the whole thing
        if (idx == -1) {
            reverse(nums, 0, nums.length - 1);
            return;
        }
        
        // 3. Find the smallest number larger than nums[idx] to its right and swap
        for (int i = nums.length - 1; i >= idx + 1; i--) {
            if (nums[i] > nums[idx]) {
                swap(nums, i, idx);
                break; // Placed INSIDE the if-block
            }
        }
        
        // 4. Reverse the remaining suffix (faster than Arrays.sort)
        reverse(nums, idx + 1, nums.length - 1);
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
}
