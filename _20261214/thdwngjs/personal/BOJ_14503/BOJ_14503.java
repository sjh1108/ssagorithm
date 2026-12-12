import java.io.*;
import java.util.*;

class Main {
    /*
     * [BOJ] 14503_로봇 청소기 / 골드 5 / 송주헌
     * 단순 구현 문제
     * 북 : 0 / 동 : 1 / 남 : 2 / 서 : 3 으로 표시되는 격자 평면에서 
     * 로봇 청소기를 규칙에 맞게 이동시키며 청소한 양을 연산하는 것
     * 
     * 1. 로봇 청소기의 위치가 더러우면 청소한다
     * 2. 주변 4방향에 청소할 공간이 없으면 현재 방향대로 후진한다.
     * 2_1. 후진할 수 없는 경우(후진 방향에 벽이 있는 경우) 정지
     * 3. 주변 4방향에 청소하지 않은 구역이 있다면 반시계방향으로 회전 한 후
     *  해당 방향으로 이동
     * 
     * 2번과 3번은 반대로 수행해도 될 것으로 보임
     * -> 결국 1바퀴 돌면 원래 방향으로 돌아오기 때문
     */
    private static int N, M;
    
    private static int x, y, d;
    private static int cnt;
    private static int[] dx = {-1, 0, 1, 0};
    private static int[] dy = {0, 1, 0, -1};

    private static int[][] map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        x = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());
        
        map = new int[N][M];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        // System.out.println(x + " " + y + " " + d);
        // System.out.println(map[x][y]);

        cleaningLoop:
        while(true){
            // 현재 칸 청소
            if(isDirty(x, y)){
                clean(x, y);
            }

            // 반시계 방향으로 회전하며 청소되지 않은 빈 칸 찾기
            for(int i = 1; i <= 4; i++){
                d = (d + 3) % 4;
                
                int nx = x + dx[d];
                int ny = y + dy[d];

                if(isNotMovable(nx, ny)) continue;

                if(isDirty(nx, ny)){
                    x = nx;
                    y = ny;

                    continue cleaningLoop;
                }
            }

            // 회전 중 빈칸 없는 경우 후진, 후진 불가 시 정지
            int nx = x - dx[d];
            int ny = y - dy[d];

            if(isNotMovable(nx, ny)) break;
            x = nx;
            y = ny;
        }

        System.out.println(cnt);
    }

    private static boolean isDirty(int x, int y){
        return map[x][y] == 0;
    }

    private static void clean(int x, int y){
        map[x][y] = -1;
        cnt++;
    }

    private static boolean isNotMovable(int x, int y){
        return x < 0 || x >= N || y < 0 || y >= M || map[x][y] == 1;
    }
}