import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, ArrayDeque<Integer>> adj = new HashMap<>(n * 2);
        Map<Integer, Integer> deg = new HashMap<>(n * 2); // out - in

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : deg.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        int[] path = new int[n + 1];
        int idx = n;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            ArrayDeque<Integer> nb = adj.get(curr);
            if (nb != null && !nb.isEmpty()) {
                stack.push(nb.poll());
            } else {
                path[idx--] = stack.pop();
            }
        }

        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i][0] = path[i];
            result[i][1] = path[i + 1];
        }
        return result;
    }
}