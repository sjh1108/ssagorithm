package silver_1;

import java.io.*;
import java.util.*;

public class Main_14218 {

    /*
     * 자료구조 및 알고리즘 : BFS
     *
     * 수도는 1로 고정, 기존 도로가 주어지면 해당 시점까지는 그래프 탐색 1번으로 다른 모든 도시까지의 거리를 전처리할 수 있음.
     * 문제는 새 도로가 추가될 때마다 질의 처리를 해야 한다는 점(최대 500회)
     * 새 도로가 추가되면 연쇄적으로 여러 도시의 수도간 거리가 갱신될 수 있음
     * 따라서 각 질의마다 그래프 탐색을 다시 하는 것은 불가피함
     *
     * 대신 국소 BFS가 가능하게끔 로직을 짜야 함
     * -> 새로 연결할 두 도시의 번호 a, b가 주어지면 일단 그 도로를 인접 리스트에 추가하고
     * -> 두 도시의 수도간 거리가 2 이상 차이나면 거리 축소가 가능해지므로
     * -> 도시 b가 더 멀다면 시작점을 도시 b로, 초기 거리를 dist[a] + 1로 잡고 국소 BFS 수행
     */

    static int n;
    static List<Integer>[] graph;
    static int[] dist; // 수도(0)와 각 도시간 거리
    static Queue<int[]> q = new ArrayDeque<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        int roads = Integer.parseInt(st.nextToken());

        graph = new List[n];
        for(int i=0; i<n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<roads; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            graph[v1].add(v2);
            graph[v2].add(v1);
        }

        dist = new int[n];
        Arrays.fill(dist, n);
        bfs(0, 0);

        StringBuilder sb = new StringBuilder();
        int query = Integer.parseInt(br.readLine());
        int temp;

        while(query-- > 0) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            graph[v1].add(v2);
            graph[v2].add(v1);
            if(dist[v2] < dist[v1]) { temp = v2; v2 = v1; v1 = temp; } // v1을 더 가까운 도시로, v2를 더 먼 도시로 고정

            if(dist[v2] - dist[v1] >= 2) bfs(v2, dist[v1] + 1); // 두 도시의 수도간 거리가 2 이상일 때만 BFS 수행

            for(int d : dist) {
                sb.append(d == n ? -1 : d).append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }

    static void bfs(int start, int sDist) {
        q.add(new int[]{start, sDist});
        dist[start] = sDist;

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int idx = cur[0];
            int nextDist = cur[1] + 1;

            for(int next : graph[idx]) {
                if(dist[next] <= nextDist) continue;
                dist[next] = nextDist;
                q.add(new int[]{next, nextDist});
            }
        }
    }

}