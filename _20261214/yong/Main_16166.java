import java.io.*;
import java.util.*;

public class Main_16166 {
    static long[][] lines;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 호선 자리만 만들어두기
        int n = Integer.parseInt(br.readLine());
        lines = new long[n][];

        for (int i = 0; i < n; i++) {
            // 역 입력
            StringTokenizer st = new StringTokenizer(br.readLine());
            int k = Integer.parseInt(st.nextToken());
            lines[i] = new long[k];

            for (int j = 0; j < k; j++) {
                lines[i][j] = Long.parseLong(st.nextToken());
            }
        }
        long target = Long.parseLong(br.readLine());
        System.out.println(bfs(target));
    }

    static int bfs(long target) {
        if (target == 0) return 0;

        int[] transfers = new int[lines.length];
        Arrays.fill(transfers, -1);
        Queue<Integer> queue = new ArrayDeque<>();

        // 0번 역에서 탈 수 있는 모든 호선은 환승 0회
        for (int i = 0; i < lines.length; i++) {
            if (contains(lines[i], 0)) {
                transfers[i] = 0;
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int cur = queue.poll();

            if (contains(lines[cur], target)) {
                return transfers[cur];
            }

            for (int next = 0; next < lines.length; next++) {
                if (transfers[next] != -1) continue;
                if (!canTransfer(lines[cur], lines[next])) continue;

                transfers[next] = transfers[cur] + 1;
                queue.offer(next);
            }
        }
        return -1;
    }
    // 환승 할수 있는지 확인
    static boolean canTransfer(long[] from, long[] to) {
        // from 호선에 있는 역들 to호선에도 있는지 체크
        for (long station : from) {
            if (contains(to, station)) return true;
        }
        return false;
    }
    // 해당 호선에 역이 있는지 체크
    static boolean contains(long[] line, long station) {
        for (long stop : line) {
            if (stop == station) return true;
        }
        return false;
    }
}