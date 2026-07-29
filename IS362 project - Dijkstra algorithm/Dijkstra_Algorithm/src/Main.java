import java.util.*;

public class Main {

    static class Node {
        int to;
        int weight;

        Node(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("==================================================");
        System.out.println("     \u001B[36mDijkstra's Shortest Path Algorithm (Java)\u001B[0m");
        System.out.println("==================================================\n");

        boolean isDirected = false;
        while (true) {
            System.out.print("Is the graph directed? (yes/no): ");
            String res = input.nextLine().trim().toLowerCase();
            if (res.equals("yes")) {
                isDirected = true;
                break;
            } else if (res.equals("no")) {
                isDirected = false;
                break;
            } else {
                System.out.println("\u001B[31mPlease type 'yes' or 'no'.\u001B[0m");
            }
        }

        int n = getPositiveInt(input, "\nEnter the number of nodes: ");

        List<List<Node>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        Set<String> addedEdges = new HashSet<>();
        List<String[]> edgeList = new ArrayList<>();

        System.out.println("\nNow enter the edges in the format:");
        System.out.println("\u001B[36mFROM TO DISTANCE\u001B[0m (e.g. '2 3 4')");
        System.out.println("Type \u001B[32m'done'\u001B[0m to finish.\n");

        if (!isDirected) {
            System.out.println("\u001B[33mNote: Since this is an undirected graph, you only need to enter each edge once (e.g., '2 3 4')\u001B[0m\n");
        }

        while (true) {
            System.out.print("> ");
            String line = input.nextLine().trim();
            if (line.equalsIgnoreCase("done")) break;

            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                System.out.println("\u001B[31mInvalid format. Use: FROM TO DISTANCE\u001B[0m");
                continue;
            }

            try {
                int from = Integer.parseInt(parts[0]);
                int to = Integer.parseInt(parts[1]);
                int weight = Integer.parseInt(parts[2]);

                if (from < 0 || from >= n || to < 0 || to >= n || weight < 0) {
                    System.out.println("\u001B[31mNode indices must be between 0 and " + (n - 1) + ", DISTANCE must be ≥ 0.\u001B[0m");
                    continue;
                }

                String edgeKey = from + "-" + to;
                if (!isDirected) edgeKey = (Math.min(from, to)) + "-" + (Math.max(from, to));

                if (addedEdges.contains(edgeKey)) {
                    System.out.println("\u001B[33mEdge already added. Skipping duplicate.\u001B[0m");
                    continue;
                }

                graph.get(from).add(new Node(to, weight));
                if (!isDirected) graph.get(to).add(new Node(from, weight));
                addedEdges.add(edgeKey);
                edgeList.add(new String[]{String.valueOf(from), String.valueOf(to), String.valueOf(weight)});

                System.out.println("\u001B[32mEdge added: " + from + " -> " + to + " (distance: " + weight + ")\u001B[0m");

                // Show current table of edges
                System.out.println("\n\u001B[36mCurrent Edges:\u001B[0m");
                System.out.printf("%-6s %-6s %-6s\n", "From", "To", "Distance");
                System.out.println("----------------------");
                for (String[] e : edgeList) {
                    System.out.printf("%-6s %-6s %-6s\n", e[0], e[1], e[2]);
                }
                System.out.println();

            } catch (NumberFormatException e) {
                System.out.println("\u001B[31mPlease enter valid integers.\u001B[0m");
            }
        }

        int source = -1;
        while (source < 0 || source >= n) {
            source = getPositiveInt(input, "\nEnter the source node (0 to " + (n - 1) + "): ");
        }

        System.out.println("\nCalculating shortest paths from node " + source + "...\n");
        DijkstraAlgorithm.computeShortestPaths(graph, source);

        int target = -1;
        while (target < 0 || target >= n) {
            target = getPositiveInt(input, "\nEnter a destination node to show its shortest path from node " + source + ": ");
        }

        DijkstraAlgorithm.printSinglePath(graph, source, target);
    }

    private static int getPositiveInt(Scanner input, String prompt) {
        int number = -1;
        while (number < 0) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                number = Integer.parseInt(line);
                if (number < 0) {
                    System.out.println("\u001B[31mPlease enter a non-negative number.\u001B[0m");
                }
            } catch (NumberFormatException e) {
                System.out.println("\u001B[31mInvalid input. Please enter an integer.\u001B[0m");
            }
        }
        return number;
    }
}
