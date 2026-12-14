import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 3: Longest Substring Without Repeating Characters (Medium)
 * Approach: sliding window. When a character repeats inside the window,
 * move the left edge just past its previous position.
 * Time: O(n), Space: O(k), where k is the number of distinct characters
 */
public class LongestSubstring {

    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastIndex.containsKey(c)) {
                left = Math.max(left, lastIndex.get(c) + 1);
            }
            lastIndex.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        LongestSubstring s = new LongestSubstring();
        System.out.println(s.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(s.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(s.lengthOfLongestSubstring("pwwkew"));   // 3
    }
}
