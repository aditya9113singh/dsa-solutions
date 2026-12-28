// longest-consecutive-sequence-in-an-array
// https://takeuforward.org/plus/dsa/problems/longest-consecutive-sequence-in-an-array
// Status: Accepted | Time: 0.746s | Memory: 111.79 KiB

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int max = 0;

        // Iterate over the set to avoid duplicate work
        for (int num : set) {
            // Only start counting if 'num' is the start of a sequence
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int cnt = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    cnt++;
                }

                max = Math.max(max, cnt);
            }
        }

        return max;
    }
}
