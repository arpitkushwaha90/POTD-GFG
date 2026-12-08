import java.util.*;

class Solution {
    static class Pair implements Comparable<Pair> {
        int weight;
        int node;

        Pair(int weight, int node) {
            this.weight = weight;
            this.node = node;
        }

        public int compareTo(Pair other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(0, 0));
        int mstWeight = 0;

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int u = curr.node;
            int w = curr.weight;

            if (visited[u]) continue;

            visited[u] = true;
            mstWeight += w;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int edgeWeight = edge.get(1);
                if (!visited[v]) {
                    pq.add(new Pair(edgeWeight, v));
                }
            }
        }

        return mstWeight;
    }
}
