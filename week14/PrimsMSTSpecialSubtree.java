package week14;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class PrimsMSTSpecialSubtree {

    static class Cost implements Comparable<Cost> {
        public int r;
        public int v;

        public Cost(int cost, int vertex) {
            this.r = cost;
            this.v = vertex;
        }

        @Override
        public int compareTo(Cost c) {
            if (r < c.r) return -1;
            if (r > c.r) return 1;
            if (v < c.v) return -1;
            if (v > c.v) return 1;
            return 0;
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

    public static long prims(int n, List<List<Cost>> adj, int start) {
        boolean[] visited = new boolean[n + 1];
        PriorityQueue<Cost> pq = new PriorityQueue<>();
        pq.offer(new Cost(0, start));

        long totalWeight = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < n) {
            Cost curr = pq.poll();
            int u = curr.v;
            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            totalWeight += curr.r;
            visitedCount++;

            for (Cost next : adj.get(u)) {
                if (!visited[next.v]) {
                    pq.offer(new Cost(next.r, next.v));
                }
            }
        }

        return totalWeight;
    }

    public static void main(String[] args) throws IOException {
        FastReader reader = new FastReader(System.in);
        int n = reader.nextInt();
        if (n <= 0) {
            return;
        }
        int m = reader.nextInt();

        List<List<Cost>> adj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = reader.nextInt();
            int v = reader.nextInt();
            int w = reader.nextInt();
            adj.get(u).add(new Cost(w, v));
            adj.get(v).add(new Cost(w, u));
        }

        int start = reader.nextInt();
        System.out.println(prims(n, adj, start));
    }
}
