package _20261214.jun.BOJ_6146;

import java.io.*;
import java.util.*;

/**
 * 백준_6146 신아를 만나러
 * 실버1 격자 BFS
 * 36916KB 260ms
  */
public class Main {

    static final int SIZE = 1003; // 좌표 범위(-500 ~ 500) + 우회 여유 공간(2)
    static final int OFFSET = 501; // 음수 좌표 보정값

    // x, y 좌표 상, 하, 좌, 우
    static final int[] dx = {0, 0, -1, 1};
    static final int[] dy = {1, -1, 0, 0};

    static int[][] grid = new int[SIZE][SIZE]; // 격자
    static int[][] dist = new int[SIZE][SIZE]; // 방문, 이동거리
    static int X, Y; // 도착점

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        X = Integer.parseInt(st.nextToken()) + OFFSET;
        Y = Integer.parseInt(st.nextToken()) + OFFSET;
        int N = Integer.parseInt(st.nextToken()); // 웅덩이 개수

        // 웅덩이 좌표 입력
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int A = Integer.parseInt(st.nextToken()) + OFFSET;
            int B = Integer.parseInt(st.nextToken()) + OFFSET;
            grid[A][B] = 1;
        }

        // 탐색
        bfs(0 + OFFSET, 0 + OFFSET); // 출발점(0, 0)

        // 출력
        System.out.println(dist[X][Y]);
    }

    // BFS
    static void bfs(int startX, int startY) {
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < SIZE; i++) {
            Arrays.fill(dist[i], -1); // 미방문은 -1
        }

        queue.offer(new int[]{startX, startY});
        dist[startX][startY] = 0;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];

            // 도착
            if (x == X && y == Y) {
                return;
            }

            // 상하좌우 탐색
            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || nx >= SIZE || ny < 0 || ny >= SIZE) {
                    continue;
                }

                if (grid[nx][ny] == 1 || dist[nx][ny] != -1) {
                    continue;
                }

                // 최소 거리 계산
                dist[nx][ny] = dist[x][y] + 1;
                queue.offer(new int[]{nx, ny});
            }
        }
    }
}
