package _20261228.jun.BOJ_17393;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        int N;
        long[] A;
        long[] B;
        int[] X;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        A = new long[N];
        B = new long[N];
        X = new int[N];

        // 입력
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Long.parseLong(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            B[i] = Long.parseLong(st.nextToken());
        }

        // 탐색
        for (int i = 0; i < N; i++) {
            int left = i + 1; // 탐색 시작 범위
            int right = N - 1;

            while (left <= right) {
                int mid = left + ((right - left) / 2);

                if (A[i] >= B[mid]) { // 칠할 수 있는 경우
                    left = mid + 1;;
                }
                else { // 칠할 수 없는 경우
                    right = mid - 1;
                }
            }

            X[i] = right - i; // 칠할 수 있는 범위
        }

        // 출력
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(X[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
