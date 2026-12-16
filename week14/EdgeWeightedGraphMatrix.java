package week14;

import java.util.ArrayList;
import java.util.List;

public class EdgeWeightedGraphMatrix {

    public static class Edge implements Comparable<Edge> {
        private final int v;
        private final int w;
        private final double weight;

        public Edge(int v, int w, double weight) {
            if (v < 0 || w < 0) {
                throw new IllegalArgumentException("Vertex index must be non-negative");
            }
            if (Double.isNaN(weight)) {
                throw new IllegalArgumentException("Weight cannot be NaN");
            }
            this.v = v;
            this.w = w;
            this.weight = weight;
        }

        public double weight() {
            return weight;
        }

        public int either() {
            return v;
        }

        public int other(int vertex) {
            if (vertex == v) {
                return w;
            }
            if (vertex == w) {
                return v;
            }
            throw new IllegalArgumentException("Invalid endpoint");
        }

        @Override
        public int compareTo(Edge that) {
            return Double.compare(this.weight, that.weight);
        }

        @Override
        public String toString() {
            return String.format("%d-%d %.2f", v, w, weight);
        }
    }

    private final int V;
    private int E;
    private final Edge[][] adj;

    public EdgeWeightedGraphMatrix(int V) {
        if (V < 0) {
            throw new IllegalArgumentException("Number of vertices must be non-negative");
        }
        this.V = V;
        this.E = 0;
        this.adj = new Edge[V][V];
    }

    public int V() {
        return V;
    }

    public int E() {
        return E;
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= V) {
            throw new IllegalArgumentException("Vertex " + v + " is out of bounds [0, " + (V - 1) + "]");
        }
    }

    public void addEdge(Edge e) {
        int v = e.either();
        int w = e.other(v);
        validateVertex(v);
        validateVertex(w);
        if (v == w || adj[v][w] != null) {
            return;
        }
        adj[v][w] = e;
        adj[w][v] = e;
        E++;
    }

    public boolean hasEdge(int v, int w) {
        validateVertex(v);
        validateVertex(w);
        return adj[v][w] != null;
    }

    public Iterable<Edge> adj(int v) {
        validateVertex(v);
        List<Edge> list = new ArrayList<>();
        for (int w = 0; w < V; w++) {
            if (adj[v][w] != null) {
                list.add(adj[v][w]);
            }
        }
        return list;
    }

    public Iterable<Edge> edges() {
        List<Edge> list = new ArrayList<>();
        for (int v = 0; v < V; v++) {
            for (int w = v + 1; w < V; w++) {
                if (adj[v][w] != null) {
                    list.add(adj[v][w]);
                }
            }
        }
        return list;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(V).append(" vertices, ").append(E).append(" edges\n");
        for (int v = 0; v < V; v++) {
            sb.append(v).append(": ");
            for (Edge e : adj(v)) {
                sb.append(e).append("  ");
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        EdgeWeightedGraphMatrix g = new EdgeWeightedGraphMatrix(4);
        g.addEdge(new Edge(0, 1, 1.5));
        g.addEdge(new Edge(1, 2, 2.0));
        g.addEdge(new Edge(2, 3, 3.5));
        // Parallel edge and self-loop should be ignored
        g.addEdge(new Edge(1, 0, 9.0));
        g.addEdge(new Edge(2, 2, 5.0));

        System.out.println("Has edge 1-0 (undirected symmetry): " + g.hasEdge(1, 0));
        System.out.println("Has self-loop 2-2: " + g.hasEdge(2, 2));
        System.out.println("Total edges (expected 3): " + g.E());
        System.out.print(g);
    }
}
