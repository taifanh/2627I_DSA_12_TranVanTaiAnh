package week12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class DirectedGraphDiameter {

    public static class DirectedEdge {
        private final int v;
        private final int w;
        private final double weight;

        public DirectedEdge(int v, int w, double weight) {
            if (weight < 0) {
                throw new IllegalArgumentException("Edge weight must be non-negative");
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
    }

    public static class EdgeWeightedDigraph {
        private final int V;
        private final List<List<DirectedEdge>> adj;

        public EdgeWeightedDigraph(int V) {
            this.V = V;
            this.adj = new ArrayList<>(V);
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }

        public int V() {
            return V;
        }

        public void addEdge(DirectedEdge e) {
            adj.get(e.from()).add(e);
        }

        public Iterable<DirectedEdge> adj(int v) {
            return adj.get(v);
        }
    }

    public static class DijkstraSP {
        private final double[] distTo;

        private static class VertexDist {
            final int vertex;
            final double dist;

            VertexDist(int vertex, double dist) {
                this.vertex = vertex;
                this.dist = dist;
            }
        }

        public DijkstraSP(EdgeWeightedDigraph g, int s) {
            distTo = new double[g.V()];
            Arrays.fill(distTo, Double.POSITIVE_INFINITY);
            distTo[s] = 0.0;

            PriorityQueue<VertexDist> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> a.dist));
            pq.offer(new VertexDist(s, 0.0));

            while (!pq.isEmpty()) {
                VertexDist curr = pq.poll();
                int v = curr.vertex;
                if (curr.dist > distTo[v]) {
                    continue;
                }
                for (DirectedEdge e : g.adj(v)) {
                    int w = e.to();
                    double newDist = distTo[v] + e.weight();
                    if (newDist < distTo[w]) {
                        distTo[w] = newDist;
                        pq.offer(new VertexDist(w, newDist));
                    }
                }
            }
        }

        public double distTo(int v) {
            return distTo[v];
        }
    }

    public static double computeDiameter(EdgeWeightedDigraph g) {
        double diameter = 0.0;
        for (int s = 0; s < g.V(); s++) {
            DijkstraSP sp = new DijkstraSP(g, s);
            for (int t = 0; t < g.V(); t++) {
                double d = sp.distTo(t);
                if (Double.isInfinite(d)) {
                    return Double.POSITIVE_INFINITY;
                }
                if (d > diameter) {
                    diameter = d;
                }
            }
        }
        return diameter;
    }

    public static double maxFiniteShortestPath(EdgeWeightedDigraph g) {
        double maxFinite = 0.0;
        for (int s = 0; s < g.V(); s++) {
            DijkstraSP sp = new DijkstraSP(g, s);
            for (int t = 0; t < g.V(); t++) {
                double d = sp.distTo(t);
                if (!Double.isInfinite(d) && d > maxFinite) {
                    maxFinite = d;
                }
            }
        }
        return maxFinite;
    }

    public static void main(String[] args) {
        EdgeWeightedDigraph g = new EdgeWeightedDigraph(4);
        g.addEdge(new DirectedEdge(0, 1, 2.0));
        g.addEdge(new DirectedEdge(1, 2, 3.0));
        g.addEdge(new DirectedEdge(2, 3, 1.0));
        g.addEdge(new DirectedEdge(3, 0, 4.0));
        g.addEdge(new DirectedEdge(0, 2, 10.0));

        double diameter = computeDiameter(g);
        double maxFinite = maxFiniteShortestPath(g);
        System.out.println("Diameter: " + diameter);
        System.out.println("Max finite shortest path: " + maxFinite);
    }
}
