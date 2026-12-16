package week12;

// Dijkstra's Algorithm in Java

import java.util.ArrayList;
import java.util.Arrays;

public class Dijkstra {

    public static void dijkstra(int[][] graph, int source) {
        ArrayList<Integer> S = new ArrayList<Integer>();
        S.add(source);
        int n = graph.length;
        int[] D = new int[n];
        int[] P = new int[n];
        for (int i = 0; i < n; i++) {
            P[i] = source;
            D[i] = graph[source][i];
        }

        boolean[] choose = new boolean[n];
        Arrays.fill(choose, false);
        choose[source] = true;
        while (S.size() < n - 1) {
            int min = Integer.MAX_VALUE;
            int x = 0;
            for (int i = 0; i < n; i++) {
                if (min > D[i] && choose[i] == false) {
                    min = D[i];
                    x = i;
                }
            }
            choose[x] = true;
            S.add(x);

            for (int i = 0; i < n; i++) {
                if (choose[i] == true) continue;
                if (D[i] > D[x] + graph[x][i]) {
                    D[i] = D[x] + graph[x][i];
                    P[i] = x;
                }
            }
        }

        StringBuilder path = new StringBuilder();
        for (int x : S) {
            if(x == source) path.append(x);
            else path.append(" -> ").append(x);
            System.out.println("Distance from " + source + " to " + x + " is " + D[x] + " | path: " + path);
        }
    }

    public static void main(String[] args) {
        int graph[][] = new int[][] {
            { 0, 0, 1, 2, 0, 0, 0 },
            { 0, 0, 2, 0, 0, 3, 0 },
            { 1, 2, 0, 1, 3, 0, 0 },
            { 2, 0, 1, 0, 0, 0, 1 },
            { 0, 0, 3, 0, 0, 2, 0 },
            { 0, 3, 0, 0, 2, 0, 1 },
            { 0, 0, 0, 1, 0, 1, 0 }
        };
        Dijkstra T = new Dijkstra();
        T.dijkstra(graph, 0);
    }
}