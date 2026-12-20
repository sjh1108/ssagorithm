package _20261221.thdwngjs.BOJ_30036;

import java.io.*;
import java.util.*;

class Main {
    private static int I, N;

    private static int x, y;
    private static int m;
    private static int inkIndex;

    private static char[] ink;
    private static char[][] map;

    private static final int U = 0;
    private static final int L = 1;
    private static final int D = 2;
    private static final int R = 3;

    private static final int[] dx = {-1, 0, 1, 0};
    private static final int[] dy = {0, -1, 0, 1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        I = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        // K = Integer.parseInt(st.nextToken());

        ink = br.readLine().toCharArray();

        x = -1;
        y = -1;
        map = new char[N][N];
        for(int i = 0; i < N; i++){
            map[i] = br.readLine().toCharArray();
            for(int j = 0; j < N; j++){
                if(map[i][j] == '@'){
                    x = i;
                    y = j;
                }
            }
        }
        map[x][y] = '.';

        inkIndex = 0;
        char[] cmdLine = br.readLine().toCharArray();
        for(char cmd : cmdLine){
            if(cmd == 'j'){
                charge();
            } 
            else if(cmd == 'J'){
                jump();
            }
            else{
                move(cmd);
            }
        }

        map[x][y] = '@';
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                sb.append(map[i][j]);
            }
            sb.append('\n');
        }
        System.out.println(sb);
    }

    private static void charge(){
        m++;
    }
    
    private static void jump(){
        boolean[][] visited = new boolean[N][N];

        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{x, y, 0});
        visited[x][y] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();

            int X = cur[0];
            int Y = cur[1];
            int cnt = cur[2];

            if(getDistance(X, Y) > m) continue;
            if(isHudle(X, Y)) map[X][Y] = ink[inkIndex];

            for(int d = 0; d < 4; d++){
                int nx = X + dx[d];
                int ny = Y + dy[d];

                if(!isIn(nx, ny) || visited[nx][ny]) continue;
                visited[nx][ny] = true;

                q.add(new int[]{nx, ny, cnt+1});
            }
        }

        inkIndex = (inkIndex+1) % I;
        m = 0;
    }
    
    private static void move(char cmd){
        int d = getDirection(cmd);

        int nx = x + dx[d];
        int ny = y + dy[d];

        if(isMovable(nx, ny)){
            x = nx;
            y = ny;
        }
    }

    private static int getDistance(int nx, int ny){
        return Math.abs(x - nx) + Math.abs(y - ny);
    }

    private static int getDirection(char cmd){
        if(cmd == 'U') return U;
        if(cmd == 'L') return L;
        if(cmd == 'R') return R;
        else return D;
    }

    private static boolean isMovable(int x, int y){
        return isIn(x, y) && !isHudle(x, y);
    }

    private static boolean isIn(int x, int y){
        return x >= 0 && x < N && y >= 0 && y < N;
    }

    private static boolean isHudle(int x, int y){
        return map[x][y] != '.';
    }
}