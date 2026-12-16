package week13;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;

public class BfsShortestReach {

    private static final int EDGE_WEIGHT = 6;

    static int[] findShortestReach(ArrayList<ArrayList<Integer>> graph, int start) {
        int n = graph.size() - 1;
        int[] costs = new int[n + 1];
        Arrays.fill(costs, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        costs[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : graph.get(u)) {
                if (costs[v] == -1) {
                    costs[v] = costs[u] + EDGE_WEIGHT;
                    queue.offer(v);
                }
            }
        }

        return costs;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int q = scanner.nextInt();
        StringBuilder out = new StringBuilder();

        while (q-- > 0) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();

            ArrayList<ArrayList<Integer>> graph = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                int u = scanner.nextInt();
                int v = scanner.nextInt();
                graph.get(u).add(v);
                graph.get(v).add(u);
            }

            int start = scanner.nextInt();
            int[] costs = findShortestReach(graph, start);

            boolean first = true;
            for (int i = 1; i <= n; i++) {
                if (i == start) {
                    continue;
                }
                if (!first) {
                    out.append(' ');
                }
                out.append(costs[i]);
                first = false;
            }
            out.append('\n');
        }

        System.out.print(out);
        scanner.close();
    }
}
