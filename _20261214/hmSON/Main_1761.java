package platinum_5;

import java.io.*;
import java.util.*;

public class Main_1761 {

    /*
     * 자료구조 및 알고리즘 : LCA(이진 점프), BFS
     *
     * 트리에서 두 노드 사이의 거리를 쿼리마다 구해야 함
     * 쿼리마다 탐색하면 O(NM) -> 불가능
     * -> 두 노드의 경로는 반드시 LCA를 거침
     * -> 2^i번째 조상(up)과 함께 그 조상까지의 거리(dist)도 테이블로 저장
     * -> LCA를 찾으며 이동한 구간의 거리를 누적하면 O(log N)에 거리 계산
     */

    static class Node {
        int id, dist;

        public Node(int id, int dist) {
            this.id = id;
            this.dist = dist;
        }
    }

    static int n, p = 1; // p = 2^p >= n을 만족하는 최소 지수
    static List<Node>[] graph;
    static int[][] up, dist; // up[i][v] = v의 2^i번째 조상, dist[i][v] = 그 조상까지의 거리
    static int[] depth;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        while((1 << p) < n) p++;

        graph = new List[n];
        for(int i=0; i<n; i++) {
            graph[i] = new ArrayList<>();
        }

        StringTokenizer st;
        for(int i=0; i<n-1; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken()) - 1;
            int v2 = Integer.parseInt(st.nextToken()) - 1;
            int d = Integer.parseInt(st.nextToken());
            graph[v1].add(new Node(v2, d));
            graph[v2].add(new Node(v1, d));
        }

        up = new int[p+1][n];
        dist = new int[p+1][n];
        depth = new int[n];

        for(int i=0; i<=p; i++) {
            Arrays.fill(up[i], -1); // -1 = 조상 없음
        }
        Arrays.fill(depth, Integer.MAX_VALUE); // 미방문 표시 겸용

        bfs();
        buildTable();

        int query = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<query; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken()) - 1;
            int v = Integer.parseInt(st.nextToken()) - 1;
            if(u == v) {
                sb.append(0).append("\n");
                continue;
            }

            sb.append(lca(u, v)).append("\n");
        }
        System.out.println(sb);
    }

    // 0번을 루트로 깊이, 부모, 부모까지의 거리 계산
    static void bfs() {
        Queue<Integer> q = new ArrayDeque<>();
        q.add(0);
        depth[0] = 0;

        while(!q.isEmpty()) {
            int cur = q.poll();
            int d = depth[cur];

            for(Node next :  graph[cur]) {
                if(depth[next.id] <= d) continue; // 부모 또는 방문한 노드
                depth[next.id] = d + 1;
                up[0][next.id] = cur;
                dist[0][next.id] = next.dist;
                q.add(next.id);
            }
        }
    }

    // 2^i번째 조상 = 2^(i-1)번째 조상의 2^(i-1)번째 조상, 거리도 두 구간의 합
    static void buildTable() {
        for(int i=1; i<=p; i++) {
            for(int j=0; j<n; j++) {
                int mid = up[i-1][j];

                if(mid != -1 && up[i-1][mid] != -1) {
                    up[i][j] = up[i-1][mid];
                    dist[i][j] = dist[i-1][j] + dist[i-1][mid];
                }
            }
        }
    }

    // LCA를 찾는 과정에서 이동한 거리를 누적해 u ~ v 거리 반환
    static int lca(int u, int v) {
        if(depth[u] < depth[v]) {
            int temp = u; u = v; v = temp;
        }

        // 깊이 차이만큼 u를 끌어올림
        int totalDist = 0, diff = depth[u] - depth[v];
        for(int i=0; i<=p; i++) {
            if(((diff >> i) & 1) == 1) {
                totalDist += dist[i][u];
                u = up[i][u];
            }
        }

        if(u == v) return totalDist; // v가 u의 조상

        // 조상이 갈리는 지점까지 함께 끌어올림
        for(int i=p; i>=0; i--) {
            if(up[i][u] != up[i][v]) {
                totalDist += dist[i][u] + dist[i][v];
                u = up[i][u];
                v = up[i][v];
            }
        }

        // u, v는 LCA의 바로 아래 자식이므로 마지막 한 칸씩 추가
        return totalDist + dist[0][u] + dist[0][v];
    }

}