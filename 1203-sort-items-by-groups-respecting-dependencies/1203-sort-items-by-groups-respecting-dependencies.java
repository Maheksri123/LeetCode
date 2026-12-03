import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                itemGroup[i] = nextGroupId++;
            } else {
                itemGroup[i] = group[i];
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>(nextGroupId);
        int[] groupInDegree = new int[nextGroupId];
        for (int g = 0; g < nextGroupId; g++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = itemGroup[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = itemGroup[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> sortedItems = topoSort(n, itemGraph, itemInDegree);
        if (sortedItems.size() != n) {
            return new int[0];
        }

        List<Integer> sortedGroups = topoSort(nextGroupId, groupGraph, groupInDegree);
        if (sortedGroups.size() != nextGroupId) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : sortedItems) {
            groupedItems.computeIfAbsent(itemGroup[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> bucket = groupedItems.get(g);
            if (bucket != null) {
                for (int item : bucket) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSort(int nodeCount, List<List<Integer>> graph, int[] inDegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodeCount);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}