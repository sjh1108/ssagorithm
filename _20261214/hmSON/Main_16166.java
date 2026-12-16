package gold_4;

import java.io.*;
import java.util.*;

public class Main_16166 {

    /*
     * 자료구조 및 알고리즘 : BFS, 해시셋
     *
     * 최대 10개 지하철 노선, 각 호선별로 최대 10개의 역에서 멈춘다.
     * 출발 역(0)에서 도착역까지의 최소 "환승" 횟수를 구한다. 즉 지하철 탑승 1회만에 도착할 수 있다면 환승 0회이다.
     * 역의 번호는 int 범위 최대값까지 주어질 수 있다. 해시셋 또는 맵이 반드시 요구된다.
     * 방문 처리 및 환승 횟수 기록을 위해 지하철 노선을 기준으로 BFS를 실행한다.
     * 출발 역(0)에서 멈추는 지하철이 1개임을 보장하지 않으며, 출발역 != 도착역임을 보장하지 않는다.
     */

    static Queue<int[]> q = new ArrayDeque<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        Set<Integer>[] stations = new Set[n];
        int visited = 0;
        int[] linked = new int[n];
        StringTokenizer st;

        for(int i=0; i<n; i++) {
            stations[i] = new HashSet<>();
            st = new StringTokenizer(br.readLine());
            int cnt = Integer.parseInt(st.nextToken());

            for(int j=0; j<cnt; j++) {
                int idx = Integer.parseInt(st.nextToken());
                if(idx == 0) {
                    q.add(new int[]{i, 0});
                    visited |= 1 << i;
                }
                stations[i].add(idx);
            }

            for(int k=0; k<i; k++) {
                if(Collections.disjoint(stations[k], stations[i])) continue;
                linked[i] |= 1 << k;
                linked[k] |= 1 << i;
            }
        }

        int end = Integer.parseInt(br.readLine());

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int idx = cur[0], transfer = cur[1];
            if(stations[idx].contains(end)) {
                System.out.println(transfer);
                return;
            }

            for(int i=0; i<n; i++) {
                int mask = 1 << i;
                if((visited & mask) != 0 || (linked[idx] & mask) == 0) continue;

                visited |= mask;
                q.add(new int[]{i, transfer + 1});
            }
        }

        System.out.println(-1);
    }

}