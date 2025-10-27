import java.util.*;

class Prim {
    static class Edge {
        int target, weight;

        Edge(int target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    public static void prim(List<List<Edge>> graph, List<String> vertices, int startVertex) {
        int n = graph.size();
        boolean[] inMST = new boolean[n];
        int[] parent = new int[n];
        int[] key = new int[n];
        Arrays.fill(key, Integer.MAX_VALUE);
        key[startVertex] = 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(i -> key[i]));
        pq.add(startVertex);

        while (!pq.isEmpty()) {
            int u = pq.poll();
            inMST[u] = true;

            for (Edge edge : graph.get(u)) {
                int v = edge.target;
                int weight = edge.weight;

                if (!inMST[v] && weight < key[v]) {
                    key[v] = weight;
                    parent[v] = u;
                    pq.add(v);
                }
            }
        }

        System.out.println("Edges in MST:");
        int totalCost = 0;
        for (int i = 0; i < n; i++) {
            if (parent[i] != -1) {
                System.out.println(vertices.get(parent[i]) + " - " + vertices.get(i));
                totalCost += key[i];
            }
        }
        System.out.println("Total cost: " + totalCost);
    }

    public static void main(String[] args) {
        List<String> vertices = Arrays.asList("A", "B", "C");

        int n = vertices.size();
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(new Edge(1, 10)); // A-B
        graph.get(1).add(new Edge(0, 10)); // B-A
        graph.get(0).add(new Edge(2, 20)); // A-C
        graph.get(2).add(new Edge(0, 20)); // C-A
        graph.get(1).add(new Edge(2, 30)); // B-C
        graph.get(2).add(new Edge(1, 30)); // C-B

        prim(graph, vertices, 0);
    }
}
