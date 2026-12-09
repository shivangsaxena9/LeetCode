class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII table covers all uppercase letters, lowercase letters, and digits (max index 122)
        boolean[][] canMap = new boolean[128][128];
        
        // Every character can match itself (0 replacements)
        for (int i = 0; i < 128; i++) {
            canMap[i][i] = true;
        }
        
        // Record all allowed single-step replacements
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Check every possible starting index in s
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!canMap[sub.charAt(j)][s.charAt(i + j)]) {
                    match = false;
                    break; // Early exit on first mismatch
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}