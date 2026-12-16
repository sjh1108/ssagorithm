package _20261214.jun.BOJ_16166;

import java.io.*;
import java.util.*;

/**
 * BOJ_16166 서울의 지하철
 * 그래프, BFS
 * 14344KB, 109ms
  */
public class Main {

    static int N; // 지하철 호선의 개수
    static int[][] line; // 각 지하철 호선이 포함하는 역의 번호
    static int target; // 도착역
    static ArrayList<Integer>[] graph; // 각 호선에서 환승 가능한 호선
    static int[] dist; // 방문 여부 및 최소 환승 횟수

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        line = new int[N + 1][];
        graph = new ArrayList[N + 1];
        dist = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int K = Integer.parseInt(st.nextToken()); // 각 호선의 역 개수
            line[i] = new int[K];
            graph[i] = new ArrayList<>();

            for (int j = 0; j < K; j++) {
                line[i][j] = Integer.parseUnsignedInt(st.nextToken());
            }
        }

        target = Integer.parseUnsignedInt(br.readLine());

        // 노선 탐색
        // 호선을 노드, 환승 관계를 간선으로 설정.
        for (int i = 1; i <= N; i++) {
            for (int j = i + 1; j <= N; j++) {
                for (int k = 0; k < line[i].length; k++) {
                    // i호선과 j호선에 같은역이 존재하면 간선 연결
                    if (lineCheck(j, line[i][k])) {
                        graph[i].add(j);
                        graph[j].add(i);
                        break; // 동일한 호선 중복 연결 방지
                    }
                }
            }
        }

        // 최소 환승 횟수 탐색, 출력
        System.out.println(bfs());
    }

    // 현재 호선에 특정 역이 있는지 확인
    static boolean lineCheck(int number, int station) {
        for (int i = 0; i < line[number].length; i++) {
            if (line[number][i] == station) {
                return true;
            }
        }
        return false;
    }

    // 최소 환승 횟수 탐색
    static int bfs() {
        // 출발역(0번) 도착역 동일
        if (target == 0) {
            return 0;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        Arrays.fill(dist, -1); // 도달할 수 없는 경우 -1을 출력한다

        // 출발역(0번)이 존재하는 모든 호선을 시작점으로 설정
        for (int i = 1; i <= N; i++) {
            if (lineCheck(i, 0)) {
                queue.offer(i);
                dist[i] = 0;
            }
        }

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            // 현재 호선에 도착역이 존재하면 환승 불필요 => 탐색 종료
            if (lineCheck(cur, target)) {
                return dist[cur];
            }

            // 환승 가능한 호선 탐색
            for (int i = 0; i < graph[cur].size(); i++) {
                int next = graph[cur].get(i);

                if (dist[next] != -1) {
                    continue;
                }

                dist[next] = dist[cur] + 1; // 환승 횟수 계산
                queue.offer(next);
            }
        }

        // 도달할 수 없는 경우 -1을 출력한다
        return -1;
    }
}
