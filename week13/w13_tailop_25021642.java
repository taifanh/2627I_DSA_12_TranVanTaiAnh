package week13;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class w13_tailop_25021642 {

    static class Cell {
        public int r, c;
        public Cell(int i, int j) {
            r = i;
            c = j;
        }
    }

    static int[][] grid;
    static boolean[][] visited;
    static int N, M;

    static int count_connected(int row, int col) {
        int cnt = 0;
        Queue<Cell> queue = new ArrayDeque<>();
        queue.add(new Cell(row, col));
        visited[row][col] = true;

        while (!queue.isEmpty()) {
            Cell curr = queue.poll();
            cnt++;

            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (dr == 0 && dc == 0) continue;
                    int nr = curr.r + dr;
                    int nc = curr.c + dc;
                    if (nr >= 0 && nr < N && nc >= 0 && nc < M && grid[nr][nc] == 1 && !visited[nr][nc]) {
                        visited[nr][nc] = true;
                        queue.add(new Cell(nr, nc));
                    }
                }
            }
        }

        return cnt;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        M = scanner.nextInt();
        grid = new int[N][M];
        visited = new boolean[N][M];
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                grid[i][j] = scanner.nextInt();
                visited[i][j] = false;
            }
        }
        int max = 0;
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                if (grid[i][j] == 0 || visited[i][j]) continue;
                int cnt = count_connected(i, j);
                if (max < cnt) max = cnt;
            }
        }

        System.out.println(max);
    }
}