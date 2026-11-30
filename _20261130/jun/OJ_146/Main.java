package _20261130.jun.OJ_146;

import java.io.*;
import java.util.*;

// OJ_146 항구 연락망의 중심
// 그래프, BFS
public class Main {

    static int N, M;
    static ArrayList<Integer>[] graph;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        graph = new ArrayList[N + 1]; // 항구 번호는 1부터 시작
        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        // 입력
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            graph[u].add(v);
            graph[v].add(u);
        }

        int port = 1; // 본부를 둘 항구
        int minCost = Integer.MAX_VALUE; // 본부 항구의 연락 비용

        // 각 항구 연락 비용 탐색
        for (int i = 1; i <= N; i++) {
            int cost = bfs(i);

            // 비용이 같으면 번호가 가장 작은 항구가 본부
            if (cost < minCost) {
                minCost = cost;
                port = i;
            }
        }

        System.out.println(port + " " + minCost);
    }

    static int bfs(int start) {
        int[] dist = new int[N + 1]; // x에서 각 항구까지의 비용
        Arrays.fill(dist, -1); // 미방문은 -1

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        dist[start] = 0;

        int cost = 0;
        while (!queue.isEmpty()) {
            int cur = queue.poll();

            for (int i = 0; i < graph[cur].size(); i++) {
                int next = graph[cur].get(i);

                if (dist[next] != -1) {
                    continue;
                }

                dist[next] = dist[cur] + 1;
                cost += dist[next]; // 연락 비용은 x에서 다른 모든 항구까지의 거리의 합
                queue.offer(next);
            }
        }

        return cost;
    }
}
