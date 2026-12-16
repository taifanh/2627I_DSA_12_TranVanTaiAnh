package week12;

import java.util.ArrayList;
import java.util.List;

public class EdgeWeightedDigraphMatrix {

    public static class DirectedEdge {
        private final int v;
        private final int w;
        private final double weight;

        public DirectedEdge(int v, int w, double weight) {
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

        public int from() {
            return v;
        }

        public int to() {
            return w;
        }

        public double weight() {
            return weight;
        }

        @Override
        public String toString() {
            return v + "->" + w + String.format(" (%.2f)", weight);
        }
    }

    private final int V;
    private int E;
    private final DirectedEdge[][] adj;

    public EdgeWeightedDigraphMatrix(int V) {
        if (V < 0) {
            throw new IllegalArgumentException("Number of vertices must be non-negative");
        }
        this.V = V;
        this.E = 0;
        this.adj = new DirectedEdge[V][V];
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

    public void addEdge(DirectedEdge e) {
        int v = e.from();
        int w = e.to();
        validateVertex(v);
        validateVertex(w);
        if (adj[v][w] != null) {
            return;
        }
        adj[v][w] = e;
        E++;
    }

    public boolean hasEdge(int v, int w) {
        validateVertex(v);
        validateVertex(w);
        return adj[v][w] != null;
    }

    public Iterable<DirectedEdge> adj(int v) {
        validateVertex(v);
        List<DirectedEdge> list = new ArrayList<>();
        for (int w = 0; w < V; w++) {
            if (adj[v][w] != null) {
                list.add(adj[v][w]);
            }
        }
        return list;
    }

    public Iterable<DirectedEdge> edges() {
        List<DirectedEdge> list = new ArrayList<>();
        for (int v = 0; v < V; v++) {
            for (int w = 0; w < V; w++) {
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
            for (DirectedEdge e : adj(v)) {
                sb.append(e).append("  ");
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        EdgeWeightedDigraphMatrix g = new EdgeWeightedDigraphMatrix(4);
        g.addEdge(new DirectedEdge(0, 1, 2.5));
        g.addEdge(new DirectedEdge(0, 2, 1.0));
        g.addEdge(new DirectedEdge(1, 3, 3.0));
        g.addEdge(new DirectedEdge(2, 3, 4.5));
        // Parallel edge 0->1 should be ignored
        g.addEdge(new DirectedEdge(0, 1, 9.9));

        System.out.println("Has edge 0->1: " + g.hasEdge(0, 1));
        System.out.println("Has edge 3->0: " + g.hasEdge(3, 0));
        System.out.println("Total edges (expected 4): " + g.E());
        System.out.print(g);
    }
}
