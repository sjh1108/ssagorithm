import java.io.*;
import java.util.*;
public class Main_6146 {
    static int targetRow, targetCol;
    static int[][] map;
    static int mapRow, mapCol;
    static int[][] dt = {{-1,0},{0,1},{1,0},{0,-1}};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int sinaX = Integer.parseInt(st.nextToken());
        int sinaY = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());

        // 맵 최소, 최대 크기 초기화
        int xMax = Math.max(0, sinaX);
        int xMin = Math.min(0, sinaX);
        int yMax = Math.max(0, sinaY);
        int yMin = Math.min(0, sinaY);

        // 웅덩이 입력받기, 최대 크기 및 최소 크기 갱신
        int[][] pool = new int[N][2];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            pool[i][0] = y;
            pool[i][1] = x;
            xMax = Math.max(xMax, x);
            xMin = Math.min(xMin, x);
            yMax = Math.max(yMax, y);
            yMin = Math.min(yMin, y);
        }

        // 테두리 추가
        xMax++;
        xMin--;
        yMax++;
        yMin--;

        // 맵 크기 계산
        mapRow = yMax - yMin + 1;
        mapCol = xMax - xMin + 1;
        map = new int[mapRow][mapCol];

        // 웅덩이 좌표 수정
        for(int[] p: pool){
            // System.out.println("p: "+ p[0] + " "+ p[1]);
            map[p[0] - yMin][p[1] - xMin] = -1;
        }

        int startRow = 0 - yMin;
        int startCol = 0 - xMin;
        targetRow = sinaY - yMin;
        targetCol = sinaX - xMin;

        int result = bfs(startRow,startCol);
        System.out.println(result);
    }

    public static int bfs(int startRow, int startCol){
        int dist = 0;
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[mapRow][mapCol];
        q.offer(new int[]{startRow, startCol});
        visited[startRow][startCol] = true;
        
        while(!q.isEmpty()){
            int[] cur = q.poll();
            dist = map[cur[0]][cur[1]];
            if(cur[0] == targetRow && cur[1] == targetCol){
                return dist++;
            }
            for(int d = 0; d < 4; d++){
                int nx = cur[0] + dt[d][0];
                int ny = cur[1] + dt[d][1];
                if(nx < 0 || ny < 0 || nx >= mapRow || ny >= mapCol) continue;
                if(visited[nx][ny] || map[nx][ny] == -1) continue;
                q.offer(new int[] {nx,ny});
                map[nx][ny] = dist + 1;
                visited[nx][ny] = true;
            }
        }
        return dist;
    }
}
