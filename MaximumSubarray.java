/*
 * LeetCode 53: Maximum Subarray (Medium)
 * Find the largest sum of any contiguous subarray.
 * Approach: Kadane's algorithm. At each element, either extend the
 * current subarray or start a new one.
 * Time: O(n), Space: O(1)
 */
public class MaximumSubarray {

    public int maxSubArray(int[] nums) {
        int current = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void main(String[] args) {
        MaximumSubarray s = new MaximumSubarray();
        System.out.println(s.maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(s.maxSubArray(new int[] {1}));                             // 1
        System.out.println(s.maxSubArray(new int[] {5, 4, -1, 7, 8}));                // 23
    }
}
