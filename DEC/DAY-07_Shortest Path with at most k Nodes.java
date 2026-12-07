// Shortest Path with at most k Nodes

import java.util.Arrays;

class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        if (src == dst) {
            return 0;
        }

        final int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        // At most k intermediate nodes means at most k + 1 edges
        for (int i = 0; i <= k; i++) {
            int[] nextDist = Arrays.copyOf(dist, V);
            boolean updated = false;

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != INF && dist[u] + w < nextDist[v]) {
                    nextDist[v] = dist[u] + w;
                    updated = true;
                }
            }

            dist = nextDist;
            if (!updated) {
                break;
            }
        }

        return dist[dst] == INF ? -1 : dist[dst];
    }
}
