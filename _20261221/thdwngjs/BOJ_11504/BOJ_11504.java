package _20261221.thdwngjs.BOJ_11504;

import java.io.*;
import java.util.*;

class Main {
    private static int N, M;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        StringTokenizer st;
        while(T-- > 0){
            st = new StringTokenizer(br.readLine());

            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());

            int X = readNumber(new StringTokenizer(br.readLine()));
            int Y = readNumber(new StringTokenizer(br.readLine()));

            st = new StringTokenizer(br.readLine());
            int[] arr = new int[N];
            for(int i = 0; i < N; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int cnt = 0;
            for(int i = 0; i < N; i++){
                long z = 0;
                for(int j = 0; j < M; j++){
                    z *= 10;
                    z += arr[(i + j) % N];
                }

                if(X <= z && z <= Y){
                    cnt++;
                }
            }

            sb.append(cnt);
            sb.append('\n');
        }

        System.out.print(sb);
    }

    private static int readNumber(StringTokenizer st){
        int num = 0;

        for(int i = 0; i < M; i++){
            num *= 10;
            num += Integer.parseInt(st.nextToken());
        }

        return num;
    }
}
