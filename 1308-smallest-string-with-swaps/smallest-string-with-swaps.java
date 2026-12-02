class Solution {
    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, int[]> componentFreq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentFreq.computeIfAbsent(root, k -> new int[26])[s.charAt(i) - 'a']++;
        }

        Map<Integer, Integer> componentPtr = new HashMap<>();
        char[] result = new char[n];

        for (int i = 0; i < n; i++) {
            int root = find(i);
            int[] freq = componentFreq.get(root);
            int ptr = componentPtr.getOrDefault(root, 0);

            while (freq[ptr] == 0) {
                ptr++;
            }

            result[i] = (char) ('a' + ptr);
            freq[ptr]--;
            componentPtr.put(root, ptr);
        }

        return new String(result);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}