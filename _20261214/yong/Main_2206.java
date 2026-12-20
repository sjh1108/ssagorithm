import java.util.*;
import java.io.*;
public class Main_2206 {
    static int N, M;
    static boolean[][] walls;
    static int[][] dt = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}}; // 상, 우, 하, 좌
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        walls = new boolean[N][M];
        for(int i = 0; i < N; i++){
            String line = br.readLine();
            for(int j = 0; j < M; j++){
                if(line.charAt(j) == '1'){
                    walls[i][j] = true;
                }
            }
        }
        int answer = bfs(0,0);
        System.out.println(answer);
    }
    public static class Node{
        int x; int y; int depth;
        boolean wallBreak;
        // x, y, 벽 부술수 있는지
        Node(int x, int y, boolean wallBreak, int depth){
            this.x = x;
            this.y = y;
            this.wallBreak = wallBreak;
            this.depth = depth;
        }
    }
    public static int bfs(int sx, int sy){
        int result = -1;
        Queue<Node> q = new ArrayDeque<>();
        q.offer(new Node(sx,sy,true,1));
        // 0 은 벽을 부술수 있는 상태, 1은 이미 부순 상태
        boolean[][][] visited = new boolean[2][N][M];
        visited[0][sx][sy] = true;

        while(!q.isEmpty()){
            Node now = q.poll();
            if(now.x == N-1 && now.y == M-1){
                return now.depth;
            }
            for(int d = 0; d < 4; d++){
                int nx = now.x + dt[d][0];
                int ny = now.y + dt[d][1];
                boolean nextCanBreak = now.wallBreak;
                int depth = now.depth;
                // 맵 밖인지 체크
                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;
                // 벽 부술수 있다면 부수고 이동
                if(walls[nx][ny]){
                    if(!nextCanBreak) continue;
                    nextCanBreak = false;
                }
                // 부술수 있는 상태면 0 아니면 1
                int state = nextCanBreak ? 0 : 1;
                if(visited[state][nx][ny]) continue;

                visited[state][nx][ny] = true;
                q.offer(new Node(nx, ny, nextCanBreak, depth + 1));

            }
        }
        return result;
    }
}