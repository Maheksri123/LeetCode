import java.util.*;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        // Memoize (i, j, diff) -> Boolean; offset diff by 1000 so array indices are non-negative.
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean ans = false;

        // 1. Expand a digit run in s1 (adds positive length to s1's side).
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand a digit run in s2 (adds positive length to s2's side -> decreases diff).
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. s1 is ahead of s2: consume one letter from s2 to reduce diff.
        else if (diff > 0) {
            if (j < m && dfs(s1, s2, i, j + 1, diff - 1, memo)) {
                ans = true;
            }
        }
        // 4. s2 is ahead of s1: consume one letter from s1 to increase diff.
        else if (diff < 0) {
            if (i < n && dfs(s1, s2, i + 1, j, diff + 1, memo)) {
                ans = true;
            }
        }
        // 5. Aligned (diff == 0): both letters must match directly.
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }

        memo[i][j][diff + 1000] = ans;
        return ans;
    }
}