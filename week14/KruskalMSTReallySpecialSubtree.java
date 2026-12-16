package week14;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KruskalMSTReallySpecialSubtree {

    static class Edge implements Comparable<Edge> {
        final int u;
        final int v;
        final int weight;

        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            if (this.weight != other.weight) {
                return Integer.compare(this.weight, other.weight);
            }
            long sumThis = (long) this.u + this.v + this.weight;
            long sumOther = (long) other.u + other.v + other.weight;
            return Long.compare(sumThis, sumOther);
        }
    }

    static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n + 1];
            rank = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    static class FastReader {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastReader(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return -1;
            }

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }

            int res = 0;
            while (c > 32) {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res * sign;
        }
    }

    public static long kruskals(int gNodes, List<Edge> edges) {
        Collections.sort(edges);
        UnionFind uf = new UnionFind(gNodes);

        long totalWeight = 0;
        int edgesUsed = 0;
        for (Edge edge : edges) {
            if (uf.union(edge.u, edge.v)) {
                totalWeight += edge.weight;
                edgesUsed++;
                if (edgesUsed == gNodes - 1) {
                    break;
                }
            }
        }
        return totalWeight;
    }

    public static void main(String[] args) throws IOException {
        FastReader reader = new FastReader(System.in);
        int gNodes = reader.nextInt();
        if (gNodes <= 0) {
            return;
        }
        int gEdges = reader.nextInt();

        List<Edge> edges = new ArrayList<>(gEdges);
        for (int i = 0; i < gEdges; i++) {
            int u = reader.nextInt();
            int v = reader.nextInt();
            int w = reader.nextInt();
            edges.add(new Edge(u, v, w));
        }

        System.out.println(kruskals(gNodes, edges));
    }
}
