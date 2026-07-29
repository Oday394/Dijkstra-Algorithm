import java.util.*;

public class DijkstraAlgorithm {

    static class Pair implements Comparable<Pair> {
        int node;
        int cost;

        Pair(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair other) {
            return Integer.compare(this.cost, other.cost);
        }
    }

    public static void computeShortestPaths(List<List<Main.Node>> graph, int source) {
        int n = graph.size();
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(source, 0));

        while (!pq.isEmpty()) {
            Pair current = pq.poll();
            int u = current.node;

            if (visited[u]) continue;
            visited[u] = true;

            for (Main.Node neighbor : graph.get(u)) {
                int v = neighbor.to;
                int weight = neighbor.weight;

                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    prev[v] = u;
                    pq.add(new Pair(v, dist[v]));
                }
            }
        }

        System.out.println("============= All Shortest Paths =============\n");
        System.out.printf("%-10s %-10s %-30s\n", "To Node", "Cost", "Path");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.printf("%-10d %-10s %-30s\n", i, "∞", "(unreachable)");
            } else {
                String path = getPath(i, prev);
                System.out.printf("%-10d %-10d %-30s\n", i, dist[i], path);
            }
        }
    }

    public static void printSinglePath(List<List<Main.Node>> graph, int source, int target) {
        int n = graph.size();
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(source, 0));

        while (!pq.isEmpty()) {
            Pair current = pq.poll();
            int u = current.node;

            if (visited[u]) continue;
            visited[u] = true;

            for (Main.Node neighbor : graph.get(u)) {
                int v = neighbor.to;
                int weight = neighbor.weight;

                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    prev[v] = u;
                    pq.add(new Pair(v, dist[v]));
                }
            }
        }

        System.out.println("\n============= Shortest Path Summary =============");
        if (dist[target] == Integer.MAX_VALUE) {
            System.out.println("No path from node " + source + " to node " + target + ".");
        } else {
            String path = getPath(target, prev);
            System.out.println("The shortest path from node " + source + " to node " + target + " is:");
            System.out.println("   Path: " + path);
            System.out.println("   Cost: " + dist[target]);
        }
    }

    private static String getPath(int node, int[] prev) {
        if (prev[node] == -1) return Integer.toString(node);
        return getPath(prev[node], prev) + " -> " + node;
    }
}
