class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // canMap[oldChar][newChar] = true if oldChar can be replaced with newChar
        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char targetChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if (targetChar != subChar && !canMap[subChar][targetChar]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}