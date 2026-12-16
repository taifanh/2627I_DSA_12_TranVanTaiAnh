package week12;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class DijkstraShortestReachTreeSet {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int vertex;
        int dist;

        Node(int vertex, int dist) {
            this.vertex = vertex;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node other) {
            if (this.dist != other.dist) {
                return Integer.compare(this.dist, other.dist);
            }
            return Integer.compare(this.vertex, other.vertex);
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

    public static int[] shortestReach(int n, List<List<Edge>> adj, int s) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;

        TreeSet<Node> pq = new TreeSet<>();
        pq.add(new Node(s, 0));

        while (!pq.isEmpty()) {
            Node curr = pq.pollFirst();
            int u = curr.vertex;
            int d = curr.dist;

            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                int newDist = d + edge.weight;
                if (newDist < dist[v]) {
                    if (dist[v] != Integer.MAX_VALUE) {
                        pq.remove(new Node(v, dist[v]));
                    }
                    dist[v] = newDist;
                    pq.add(new Node(v, newDist));
                }
            }
        }

        int[] result = new int[n - 1];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (i == s) {
                continue;
            }
            result[idx++] = (dist[i] == Integer.MAX_VALUE) ? -1 : dist[i];
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        FastReader reader = new FastReader(System.in);
        int t = reader.nextInt();
        if (t <= 0) {
            return;
        }

        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = reader.nextInt();
            int m = reader.nextInt();

            List<List<Edge>> adj = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                int u = reader.nextInt();
                int v = reader.nextInt();
                int w = reader.nextInt();
                adj.get(u).add(new Edge(v, w));
                adj.get(v).add(new Edge(u, w));
            }

            int s = reader.nextInt();
            int[] ans = shortestReach(n, adj, s);

            for (int i = 0; i < ans.length; i++) {
                if (i > 0) {
                    out.append(' ');
                }
                out.append(ans[i]);
            }
            out.append('\n');
        }

        System.out.print(out);
    }
}
