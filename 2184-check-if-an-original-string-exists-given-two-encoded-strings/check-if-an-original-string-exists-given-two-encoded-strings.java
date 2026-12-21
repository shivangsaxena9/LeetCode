class Solution {
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        visited = new boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;
        if (diff == 0 && i < n && j < m && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
            return s1.charAt(i) == s2.charAt(j) && dfs(s1, s2, i + 1, j + 1, 0);
        }
        if (i < n && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    return true;
                }
            }
            return false;
        }
        if (j < m && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    return true;
                }
            }
            return false;
        }
        if (diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
            return dfs(s1, s2, i, j + 1, diff - 1);
        }
        if (diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
            return dfs(s1, s2, i + 1, j, diff + 1);
        }

        return false;
    }
}