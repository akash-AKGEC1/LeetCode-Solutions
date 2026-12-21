
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    boolean dfs(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Process digits from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            while (i < s1.length() && Character.isDigit(s1.charAt(i))) {
                num = num * 10 + (s1.charAt(i) - '0');
                i++;

                if (dfs(s1, s2, i, j, diff + num))
                    return true;
            }
            return false;
        }

        // Process digits from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            while (j < s2.length() && Character.isDigit(s2.charAt(j))) {
                num = num * 10 + (s2.charAt(j) - '0');
                j++;

                if (dfs(s1, s2, i, j, diff - num))
                    return true;
            }
            return false;
        }

        // Match letters or consume pending wildcard characters
        if (diff > 0 && j < s2.length()) {
            return dfs(s1, s2, i, j + 1, diff - 1);
        }

        if (diff < 0 && i < s1.length()) {
            return dfs(s1, s2, i + 1, j, diff + 1);
        }

        if (i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)) {
            return dfs(s1, s2, i + 1, j + 1, diff);
        }

        return false;
    }
}
