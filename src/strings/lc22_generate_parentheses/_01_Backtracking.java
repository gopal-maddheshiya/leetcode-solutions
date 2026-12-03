package strings.lc22_generate_parentheses;

import java.util.ArrayList;
import java.util.List;

public class _01_Backtracking {
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        solve(result, "", 0, 0, n);
        return result;
    }

    public static void solve(List<String> result, String current, int open, int close, int n) {
        if (current.length() == 2 * n) {
            result.add(current);
            return;
        }

        if (open < n) {
            solve(result, current + "(", open + 1, close, n);
        }

        if (close < open) {
            solve(result, current + ")", open, close + 1, n);
        }
    }

    public static void main(String[] args) {
        System.out.println(generateParenthesis(3));
        System.out.println(generateParenthesis(1));
    }
}
