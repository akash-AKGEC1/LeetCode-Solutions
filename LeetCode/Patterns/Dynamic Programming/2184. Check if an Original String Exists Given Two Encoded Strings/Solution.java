
class Solution {
    public boolean possiblyEquals(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        boolean[][][] dp = new boolean[n + 1][m + 1][2001];

        // diff ko 1000 shift karke store karenge
        dp[0][0][1000] = true;

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                for (int d = 0; d <= 2000; d++) {

                    if (!dp[i][j][d]) continue;

                    int diff = d - 1000;

                    // Digits from s1
                    if (i < n && Character.isDigit(s1.charAt(i))) {
                        int num = 0;

                        for (int k = i; k < n && k < i + 3
                                && Character.isDigit(s1.charAt(k)); k++) {
                            num = num * 10 + s1.charAt(k) - '0';
                            dp[k + 1][j][d + num] = true;
                        }
                    }

                    // Digits from s2
                    if (j < m && Character.isDigit(s2.charAt(j))) {
                        int num = 0;

                        for (int k = j; k < m && k < j + 3
                                && Character.isDigit(s2.charAt(k)); k++) {
                            num = num * 10 + s2.charAt(k) - '0';
                            dp[i][k + 1][d - num] = true;
                        }
                    }

                    // Consume pending characters
                    if (diff > 0 && j < m &&
                            !Character.isDigit(s2.charAt(j))) {
                        dp[i][j + 1][d - 1] = true;
                    }

                    else if (diff < 0 && i < n &&
                            !Character.isDigit(s1.charAt(i))) {
                        dp[i + 1][j][d + 1] = true;
                    }

                    // Match letters
                    else if (diff == 0 && i < n && j < m &&
                            !Character.isDigit(s1.charAt(i)) &&
                            !Character.isDigit(s2.charAt(j)) &&
                            s1.charAt(i) == s2.charAt(j)) {
                        dp[i + 1][j + 1][d] = true;
                    }
                }
            }
        }

        return dp[n][m][1000];
    }
}
