class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        right[n - 1] = 1;
        right[n - 2] = 2;

        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        for (int i = 0; i < n; i++) {
            if (i >= 1) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            if (i >= 1 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int step = diff / 2;
                    int runLeft = (i >= 2 && nums[i - 1] - nums[i - 2] == step) ? left[i - 1] : 1;
                    int runRight = (i + 2 < n && nums[i + 2] - nums[i + 1] == step) ? right[i + 1] : 1;
                    ans = Math.max(ans, runLeft + runRight + 1);
                }
            }
        }

        return ans;
    }
}