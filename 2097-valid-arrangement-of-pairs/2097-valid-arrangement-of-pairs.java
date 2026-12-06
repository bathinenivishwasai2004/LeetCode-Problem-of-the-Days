
class Solution {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    List<int[]> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build adjacency list
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(ans);

        return ans.toArray(new int[ans.size()][]);
    }

    void dfs(int node) {

        List<Integer> list = graph.get(node);

        while (list != null && !list.isEmpty()) {

            int next = list.remove(list.size() - 1);

            dfs(next);

            ans.add(new int[]{node, next});
        }
    }
}
