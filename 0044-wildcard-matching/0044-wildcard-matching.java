
class Solution {
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();

        Boolean[][] dp = new Boolean[n + 1][m + 1];

        return f(n - 1, m - 1, s, p, dp);
    }

    public boolean f(int i, int j, String s1, String s2, Boolean[][] dp) {

        // Both strings are exhausted
        if (i < 0 && j < 0) {
            return true;
        }

        // Pattern is exhausted but string is not
        if (j < 0) {
            return false;
        }

        // String is exhausted but pattern remains
        if (i < 0) {
            for (int k = 0; k <= j; k++) {
                if (s2.charAt(k) != '*') {
                    return false;
                }
            }
            return true;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        // Characters match or pattern contains '?'
        if (s1.charAt(i) == s2.charAt(j) || s2.charAt(j) == '?') {
            return dp[i][j] = f(i - 1, j - 1, s1, s2, dp);
        }

        // Pattern contains '*'
        if (s2.charAt(j) == '*') {
            return dp[i][j] =
                f(i - 1, j, s1, s2, dp) ||
                f(i, j - 1, s1, s2, dp);
        }

        return dp[i][j] = false;
    }
}
