class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = groupId++;
        }
        List<Integer>[] itemGraph = new List[n];
        List<Integer>[] groupGraph = new List[groupId];
        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < groupId; i++) groupGraph[i] = new ArrayList<>();
        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[groupId];
        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemGraph[b].add(i);
                itemIndeg[i]++;
                if (group[b] != group[i]) {
                    groupGraph[group[b]].add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }
        List<Integer> itemOrder = topoSort(itemGraph, itemIndeg, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndeg, groupId);
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];
        List<Integer>[] groupItems = new List[groupId];
        for (int i = 0; i < groupId; i++) groupItems[i] = new ArrayList<>();
        for (int item : itemOrder) groupItems[group[item]].add(item);
        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupItems[g]) res[idx++] = item;
        }
        return res;
    }
    private List<Integer> topoSort(List<Integer>[] graph, int[] indeg, int size) {
        int[] queue = new int[size];
        int head = 0, tail = 0;
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) queue[tail++] = i;
        }
        List<Integer> order = new ArrayList<>(size);
        while (head < tail) {
            int u = queue[head++];
            order.add(u);
            for (int v : graph[u]) {
                if (--indeg[v] == 0) queue[tail++] = v;
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }
}