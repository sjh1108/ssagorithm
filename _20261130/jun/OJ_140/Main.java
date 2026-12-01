package _20261130.jun.OJ_140;

import java.io.*;
import java.util.*;

// OJ_140 목장 물통 놓을 자리
// 그리디, 중앙값
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] x = new int[N];

        // 입력
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            x[i] = Integer.parseInt(st.nextToken());
        }

        // 좌표 정렬 후 중앙값 선택
        Arrays.sort(x);
        int P = x[(N - 1) / 2]; // 최소 거리 합을 내는 자리가 여럿이면 가장 작은 좌표를 출력

        long sum = 0L; // 최소거리 합. 거리 합은 32비트 정수 범위를 넘을 수 있다
        for (int i = 0; i < N; i++) {
            sum += Math.abs(x[i] - P);
        }

        System.out.println(sum + " " + P);
    }
}