package week13;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindEventualSafeStates {

    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int SAFE = 2;

    public static List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] state = new int[n];
        List<Integer> safeNodes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (isSafe(i, graph, state)) {
                safeNodes.add(i);
            }
        }
        return safeNodes;
    }

    private static boolean isSafe(int u, int[][] graph, int[] state) {
        if (state[u] != UNVISITED) {
            return state[u] == SAFE;
        }

        state[u] = VISITING;
        for (int v : graph[u]) {
            if (!isSafe(v, graph, state)) {
                return false;
            }
        }

        state[u] = SAFE;
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        int[][] graph = new int[n][];
        for (int i = 0; i < n; i++) {
            int k = scanner.nextInt();
            graph[i] = new int[k];
            for (int j = 0; j < k; j++) {
                graph[i][j] = scanner.nextInt();
            }
        }
        scanner.close();

        List<Integer> result = eventualSafeNodes(graph);
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(result.get(i));
        }
        System.out.println(out);
    }
}
