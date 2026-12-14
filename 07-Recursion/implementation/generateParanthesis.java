
import java.util.*;

class Solution {

    public List<String> generateParenthesis(int n) {

        // Step 1: Create a list to store answers
        List<String> ans = new ArrayList<>();

        // Step 2: Start recursion with 0 opening and 0 closing brackets
        solve(0, 0, n, "", ans);

        // Step 3: Return all generated combinations
        return ans;
    }

    public void solve(int open, int close, int n,
                      String current, List<String> ans) {

        // Step 4: Base case
        if (current.length() == 2 * n) {
            ans.add(current);
            return;
        }

        // Step 5: Try adding opening bracket
        if (open < n) {
            solve(open + 1, close, n, current + "(", ans);
        }

        // Step 6: Try adding closing bracket
        if (close < open) {
            solve(open, close + 1, n, current + ")", ans);
        }
    }
}
