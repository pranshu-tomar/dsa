import java.util.ArrayDeque;
import java.util.Deque;

/*
 * LeetCode 20: Valid Parentheses (Easy)
 * Check that every bracket is closed by the same type, in the correct order.
 * Approach: push the expected closing bracket on a stack and match it later.
 * Time: O(n), Space: O(n)
 */
public class ValidParentheses {

    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParentheses s = new ValidParentheses();
        System.out.println(s.isValid("()[]{}")); // true
        System.out.println(s.isValid("(]"));     // false
        System.out.println(s.isValid("([])"));   // true
    }
}
