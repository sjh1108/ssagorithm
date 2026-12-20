package gold_3;

import java.io.*;
import java.util.*;

public class Main_14621 {

    /*
     * 자료구조 및 알고리즘 : 유니온 파인드, MST
     *
     * 기본 MST에 노드 구분이 추가된 형태
     * 남초 대학교(M)와 여초 대학교(W) 간의 연결만 가능(같은 분류끼리 연결할 수 없음)
     * - 모든 간선을 거리 오름차순으로 정렬
     * - 정렬된 간선을 순차 조회. 두 대학의 분류가 동일하거나, 사이클을 발생시키면 건너뛰기
     * - 간선이 설치될 때마다 그룹 수 카운트 및 총 거리 합산
     */

    // 간선 클래스
    // 두 대학 번호와 거리 정보 관리, 정렬시 거리 오름차순 적용
    static class Edge implements Comparable<Edge> {
        int v1, v2, dist;

        public Edge(int v1, int v2, int dist) {
            this.v1 = v1;
            this.v2 = v2;
            this.dist = dist;
        }

        @Override
        public int compareTo(Edge o) {
            return this.dist - o.dist;
        }
    }

    // 루트가 아닌 노드는 양수 -> 상위 노드 번호 저장
    // 루트인 노드는 음수 -> 자신이 속한 그룹의 크기 저장
    static int[] parent;
    static Edge[] edges;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        parent = new int[v+1];
        Arrays.fill(parent, -1); // 초기 : 모든 노드는 각 그룹의 루트임

        boolean[] majority = new boolean[v+1];
        st = new StringTokenizer(br.readLine());
        for(int i=1; i<=v; i++) {
            majority[i] = st.nextToken().charAt(0) == 'M'; // 남초 : true, 여초 : false로 저장
        }

        edges = new Edge[e];
        for(int i=0; i<e; i++) {
            st = new StringTokenizer(br.readLine());
            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());
            int dist = Integer.parseInt(st.nextToken());
            edges[i] = new Edge(v1, v2, dist);
        }

        Arrays.sort(edges);

        int totalDist = 0;
        for(Edge edge : edges) {
            if(majority[edge.v1] == majority[edge.v2]) continue; // 두 대학 분류가 같음
            boolean isLinked = union(edge.v1, edge.v2);
            if(!isLinked) continue; // 사이클 발생

            v--;
            totalDist += edge.dist;

            // 모든 대학 연결 성공
            if(v == 1) {
                System.out.println(totalDist);
                return;
            }
        }

        // 연결 실패
        System.out.println(-1);
    }

    static int find(int x) {
        // 루트 번호부터 미리 찾기
        int root = x;
        while(parent[root] >= 0) root = parent[root];

        // 그대로 따라 올라가면서 경로 압축
        while(parent[x] >= 0) {
            int next = parent[x];
            parent[x] = root;
            x = next;
        }

        // 루트 번호 반환
        return root;
    }

    static boolean union(int a, int b) {
        int ra = find(a), rb = find(b); // 각 그룹의 루트 번호 찾기
        if(ra == rb) return false; // 사이클 발생

        // 그룹 크기 비교 및 병합
        // 작은 그룹을 큰 그룹 밑으로 붙인다
        if(parent[ra] > parent[rb]) { // 루트 노드는 각 그룹 크기를 음수로 관리하므로, 값이 더 작은 쪽이 실제로는 더 큰 그룹
            int temp = ra; ra = rb; rb = temp;
        }
        parent[ra] += parent[rb]; // 큰 그룹 : 그룹 크기 갱신(음수)
        parent[rb] = ra; // 작은 그룹 : 루트 번호 등록(양수)
        return true;
    }

}