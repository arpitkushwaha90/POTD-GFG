// Minimum Edges Between Two Vertices

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // Edge case: start and destination are the same
        if (u == v) {
            return 0;
        }

        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(u);
        visited[u] = true;
        int edges = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            edges++; // Increment edge count for the next level of neighbors

            for (int i = 0; i < levelSize; i++) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    if (neighbor == v) {
                        return edges;
                    }

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }

        // Destination vertex v is unreachable from u
        return -1;
    }
}
