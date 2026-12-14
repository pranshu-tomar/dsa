import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 1: Two Sum (Easy)
 * Return the indices of the two numbers that add up to the target.
 * Approach: store each number's index in a HashMap and look for its complement.
 * Time: O(n) average, Space: O(n)
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        TwoSum s = new TwoSum();
        System.out.println(Arrays.toString(s.twoSum(new int[] {2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(s.twoSum(new int[] {3, 2, 4}, 6)));      // [1, 2]
    }
}
