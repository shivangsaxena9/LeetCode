class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        // pre[j] = chars of s matched greedily within t[0..j)
        int[] pre = new int[m + 1];
        int p = 0;
        for (int j = 0; j < m; j++) {
            if (p < n && s.charAt(p) == t.charAt(j)) p++;
            pre[j + 1] = p;
        }
        if (p == n) return true; // already a subsequence

        // suf[j] = chars of s matched greedily (from the end) within t[j..m)
        int[] suf = new int[m + 2];
        int q = 0;
        for (int j = m - 1; j >= 0; j--) {
            if (q < n && s.charAt(n - 1 - q) == t.charAt(j)) q++;
            suf[j] = q;
        }

        // Use t[j] as the replaced character's match
        for (int j = 0; j < m; j++) {
            int matched = pre[j];            // s[0..matched) fits in t[0..j)
            if (matched >= n) return true;
            int remaining = n - matched - 1; // s[matched+1..n) must fit in t[j+1..m)
            int have = (j + 1 < m) ? suf[j + 1] : 0;
            if (have >= remaining) return true;
        }
        return false;
    }
}