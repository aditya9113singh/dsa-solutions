// find-the-repeating-and-missing-number
// https://takeuforward.org/plus/dsa/problems/find-the-repeating-and-missing-number
// Status: Accepted | Time: 0.624s | Memory: 110.27 KiB

class Solution {
    public int[] findMissingRepeatingNumbers(int[] nums) {
        long n = nums.length;
        long s1 = 0, s2 = 0;

        for (int x : nums) {
            long lx = x;
            s1 += lx;
            s2 += lx * lx;
        }

        long sn1 = n * (n + 1) / 2;
        long sn2 = n * (n + 1) * (2 * n + 1) / 6;

        long diff = s1 - sn1;          // repeating - missing
        long sqDiff = s2 - sn2;        // repeating^2 - missing^2
        long sum = sqDiff / diff;      // repeating + missing

        long repeating = (diff + sum) / 2;
        long missing = repeating - diff;

        return new int[] { (int) repeating, (int) missing };
    }
}
