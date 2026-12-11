class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // 1. Check if s is already a subsequence of t (0 replacements)
        if (isSubsequence(s, t)) {
            return true;
        }

        // earliest[k]: smallest index in t where s[0..k-1] finishes matching
        int[] earliest = new int[n + 1];
        earliest[0] = -1;
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            char targetChar = s.charAt(i);
            while (tIdx < m && t.charAt(tIdx) != targetChar) {
                tIdx++;
            }
            if (tIdx == m) {
                earliest[i + 1] = m;
            } else {
                earliest[i + 1] = tIdx;
                tIdx++;
            }
        }

        // latest[k]: largest index in t where s[k..n-1] starts matching
        int[] latest = new int[n + 1];
        latest[n] = m;
        tIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char targetChar = s.charAt(i);
            while (tIdx >= 0 && t.charAt(tIdx) != targetChar) {
                tIdx--;
            }
            if (tIdx < 0) {
                latest[i] = -1;
            } else {
                latest[i] = tIdx;
                tIdx--;
            }
        }

        // 2. Try replacing s[i] with any lowercase letter
        for (int i = 0; i < n; i++) {
            int leftEnd = earliest[i];
            int rightStart = latest[i + 1];
            if (leftEnd < m && rightStart >= 0 && leftEnd + 1 < rightStart) {
                return true;
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}