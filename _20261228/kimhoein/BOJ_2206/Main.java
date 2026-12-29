import java.util.*;
import java.io.*;

public class Main {

    public static class Node
    {
        int x;
        int y;
        int count;
        int move;

        Node(int x, int y, int count, int move)
        {
            this.x = x;
            this.y = y;
            this.count = count;
            this.move = move;
        }
    }

    static int N;
    static int M;
    static int[][] delta = {{1,0},{-1,0},{0,1},{0,-1}};
    static int[][] map;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][M];

        for(int i=0; i<N; i++)
        {
            String s = br.readLine();
            //System.out.println("i : " + i);
            for(int j =0; j<M; j++)
            {
                map[i][j] = s.charAt(j) - '0';
            }
        }

        bw.write(Integer.toString(bfs()));
        bw.flush();
        bw.close();
    }

    static int bfs()
    {
        LinkedList<Node> que = new LinkedList<Node>();

        que.add(new Node(0,0,0,0));

        boolean[][][] visit = new boolean[2][N][M];

        visit[0][0][0] = true;

        while(!que.isEmpty())
        {
            Node node = que.poll();

            if(node.x == N-1 && node.y == M-1) return node.move+1;

            for(int i=0; i<4; i++)
            {
                int count= node.count;
                int dx = node.x + delta[i][0];
                int dy = node.y + delta[i][1];

                if(!(dx >= 0 && dx < N && dy >= 0 && dy < M)) continue;
                //System.out.println("node.count " + node.count);

                //System.out.println("dx : " + dx + " dy : " + dy + " count : " + count);
                if(map[dx][dy] == 1 && node.count == 0) {
                    //System.out.println("aa");
                    count=1;
                }
                else if(map[dx][dy] == 1 && node.count == 1)continue;
                //System.out.println("dx : " + dx + " dy : " + dy + " count : " + count);
                if(visit[count][dx][dy]) continue;

                visit[count][dx][dy] = true;
                //System.out.println("input node.count " + count);
                que.add(new Node(dx,dy,count,node.move+1));
            }
        }

        return -1;
    }
}
