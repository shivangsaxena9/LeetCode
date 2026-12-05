class Solution {
    public String resultingString(String s) {
        char[] a = s.toCharArray();   
        int top = 0;
        for (int i = 0; i < a.length; i++) {
            char c = a[i];
            if (top > 0 && isConsecutive(a[top - 1], c)) {
                top--;
            } else {
                a[top++] = c;
            }
        }

        return new String(a, 0, top);
    }

    private boolean isConsecutive(char x, char y) {
        int d = Math.abs(x - y);
        return d == 1 || d == 25;
    }
}