// Euler Circuit and Path

import java.util.ArrayList;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        int oddCount = 0;
        int startNode = -1;

        for (int i = 0; i < v; i++) {
            int deg = adj.get(i).size();
            if (deg > 0 && startNode == -1) {
                startNode = i;
            }
            if (deg % 2 != 0) {
                oddCount++;
            }
        }

        // Graph has no edges
        if (startNode == -1) {
            return 2;
        }

        // Verify all vertices with edges belong to one connected component
        if (!isConnected(v, adj, startNode)) {
            return 0;
        }

        if (oddCount == 0) {
            return 2; // Eulerian Circuit
        } else if (oddCount == 2) {
            return 1; // Eulerian Path
        } else {
            return 0; // Neither
        }
    }

    private boolean isConnected(int v, ArrayList<ArrayList<Integer>> adj, int start) {
        boolean[] visited = new boolean[v];
        dfs(start, adj, visited);

        for (int i = 0; i < v; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return false;
            }
        }
        return true;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}
