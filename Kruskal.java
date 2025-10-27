import java.util.*;

class Kruskal {
    static class Edge implements Comparable<Edge> {
        int u, v, weight;

        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    static class DisjointSet {
        int[] parent, rank;

        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }

    public static void kruskal(List<String> vertices, List<Edge> edges) {
        Map<String, Integer> vertexIndex = new HashMap<>();
        for (int i = 0; i < vertices.size(); i++) {
            vertexIndex.put(vertices.get(i), i);
        }

        Collections.sort(edges);

        DisjointSet ds = new DisjointSet(vertices.size());
        int totalCost = 0;

        System.out.println("Edges in MST:");
        for (Edge edge : edges) {
            int u = edge.u;
            int v = edge.v;
            int weight = edge.weight;

            if (ds.find(u) != ds.find(v)) {
                ds.union(u, v);
                System.out.println(vertices.get(u) + " - " + vertices.get(v));
                totalCost += weight;
            }
        }
        System.out.println("Total cost: " + totalCost);
    }

    public static void main(String[] args) {
        List<String> vertices = new ArrayList<>();
        vertices.add("A");
        vertices.add("B");
        vertices.add("C");

        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 10));  // A-B
        edges.add(new Edge(0, 2, 20));  // A-C
        edges.add(new Edge(1, 2, 30));  // B-C

        kruskal(vertices, edges);
    }
}
