import java.io.*;
import java.util.*;

class Main {
    private static int N;
    private static int[][] origin, copied;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        N = Integer.parseInt(br.readLine());

        origin = new int[N][N];
        if(N == 1){
            System.out.print(br.readLine());
            return;
        }

        StringTokenizer st;
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++){
                origin[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int Q = Integer.parseInt(br.readLine());

        while(Q-- > 0){
            st = new StringTokenizer(br.readLine());
            int q = Integer.parseInt(st.nextToken());

            if(q == 1){
                query1(Integer.parseInt(st.nextToken()) - 1);
            } else{
                query2();
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int[] arr: origin){
            for(int x: arr){
                sb.append(x);
                sb.append(' ');
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }

    private static void query1(int i){
        int tmp = origin[i][N-1];
        System.arraycopy(origin[i], 0, origin[i], 1, N - 1);
        origin[i][0] = tmp;
    }
    
    private static void query2(){
        copied = new int[N][N];

        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                copied[j][N - i - 1] = origin[i][j];
            }
        }

        origin = copied;
    }
}