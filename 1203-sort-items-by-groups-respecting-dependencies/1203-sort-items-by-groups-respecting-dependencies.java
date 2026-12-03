import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<List<Integer>> groupAdj = new ArrayList<>();
        int[] groupInDegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupAdj.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemInDegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupAdj.get(group[prev]).add(group[curr]);
                    groupInDegree[group[curr]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemAdj, itemInDegree, n);
        if (itemOrder.isEmpty()) return new int[0];

        List<Integer> groupOrder = topoSort(groupAdj, groupInDegree, groupId);
        if (groupOrder.isEmpty()) return new int[0];

        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < groupId; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                res[idx++] = item;
            }
        }

        return res;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] inDegree, int totalNodes) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDegree[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return order.size() == totalNodes ? order : new ArrayList<>();
    }
}