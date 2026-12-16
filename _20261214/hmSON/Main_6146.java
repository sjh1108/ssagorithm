package silver_1;

import java.io.*;
import java.util.*;

public class Main_6146 {

    /*
     * 자료구조 및 알고리즘 : BFS
     *
     * 격자 그래프에서의 BFS인데 음수 좌표를 포함함
     * 대신 각 좌표는 -500 ~ 500 사이임을 보장하므로 최대 1001 * 1001 크기의 격자임이 보장됨
     * 따라서 오프셋 500을 적용하고 (500, 500)에서 시작하는 BFS라 생각하면 간단함
     * 웅덩이를 밟아야만 하는 경우(즉, 웅덩이를 밟지 않고 도착할 수 없는 경우)는 주어지지 않음
     *
     * FJ starts at the point (0, 0) in the coordinate plane and heads toward Bessie who is located at (X, Y) (-500 <= X <= 500; -500 <= Y <= 500).
     * 목적지 좌표 제한 없길래 여기저기 뒤지다가 원문에서 찾았음
     */

    static final int OFFSET = 500, LEN = 1001;
    static int[] dx = {-1, 0, 1, 0}, dy = {0, 1, 0, -1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int ex = Integer.parseInt(st.nextToken()) + OFFSET;
        int ey = Integer.parseInt(st.nextToken()) + OFFSET;
        int puddle = Integer.parseInt(st.nextToken());

        boolean[][] visited = new boolean[LEN][LEN];
        for(int i=0; i<puddle; i++) {
            st = new StringTokenizer(br.readLine());
            int px = Integer.parseInt(st.nextToken()) + OFFSET;
            int py = Integer.parseInt(st.nextToken()) + OFFSET;
            visited[px][py] = true;
        }

        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{OFFSET, OFFSET, 0});
        visited[OFFSET][OFFSET] = true;

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            for(int i=0; i<4; i++) {
                int nx = cur[0] + dx[i], ny = cur[1] + dy[i];
                if(!isIn(nx, ny) || visited[nx][ny]) continue;

                if(nx == ex && ny == ey) {
                    System.out.println(cur[2] + 1);
                    return;
                }
                visited[nx][ny] = true;
                q.offer(new int[]{nx, ny, cur[2] + 1});
            }
        }

        // 웅덩이를 밟아야만 하는 경우는 없다는 전제에 의해 여기까지 오는 일은 없음
        System.out.println(-1);
    }

    static boolean isIn(int x, int y) {
        return x >= 0 && x < LEN && y >= 0 && y < LEN;
    }

}