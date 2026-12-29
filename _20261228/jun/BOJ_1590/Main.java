package _20261228.jun.BOJ_1590;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        int N, T;
        int[] S, I, C;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        T = Integer.parseInt(st.nextToken());
        S = new int[N];
        I = new int[N];
        C = new int[N];

        // 입력
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            S[i] = Integer.parseInt(st.nextToken());
            I[i] = Integer.parseInt(st.nextToken());
            C[i] = Integer.parseInt(st.nextToken());
        }

        int time = Integer.MAX_VALUE;
        boolean isLate = true;

        // 이분 탐색
        for (int i = 0; i < N; i++) {
            int left = 0; // 탐색 인덱스 범위
            int right = C[i] - 1;

            while (left <= right) {
                int mid = (left + right) / 2;
                int departure = S[i] + I[i] * mid; // 버스 출발 시각

                if (departure >= T) { // 탑승 가능한 경우
                    right = mid - 1;
                } else { // 탑승 불가능한 경우
                    left = mid + 1;
                }
            }

            // 버스 탑승 가능
            if (left < C[i]) {
                int departure = S[i] + I[i] * left;
                int wait = departure - T;
                time = Math.min(time, wait); // 최소 대기시간
                isLate = false;
            }
        }

        // 출력. 캠프에 갈 수 없으면 -1을 출력.
        System.out.println(isLate ? -1 : time);
    }
}