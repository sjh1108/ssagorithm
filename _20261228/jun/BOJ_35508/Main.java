package _20261228.jun.BOJ_35508;

import java.io.*;
import java.util.*;

public class Main {

    static int N, D;
    static int[][] dish; // 요리

    static final int T = 0, A = 1, B = 2;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =  new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());
        dish = new int[N][3];

        // 입력
        for (int i = 0; i < N; i++) {
            st =  new StringTokenizer(br.readLine());
            dish[i][T] = Integer.parseInt(st.nextToken());
            dish[i][A] = Integer.parseInt(st.nextToken());
            dish[i][B] = Integer.parseInt(st.nextToken());
        }

        // 요리 시간 오름차순 정렬
        Arrays.sort(dish, Comparator.comparingInt(a -> a[T]));

        int maxTotalScore = 0; // 브루가 최대로 얻을 수 있는 점수

        // A 심사위원 점수 누적 최댓값
        int[] maxScoreA = new int[N];
        maxScoreA[0] = dish[0][A];

        // 각 인덱스 범위 까지의 최댓값 저장
        for (int i = 1; i < N; i++) {
            maxScoreA[i] = Math.max(maxScoreA[i - 1], dish[i][A]);
        }

        // 최대 점수 계산
        for (int i = 0; i < N; i++) {
            // 요리 하나 선택
            maxTotalScore = Math.max(maxTotalScore, dish[i][A] + dish[i][B]);

            int timeLimit = D - dish[i][T]; // 요리 후 남은 시간
            int right = binarySearch(timeLimit); // 추가 요리 가능 범위

            // 추가 요리 불가능
            if (right < 0) {
                continue;
            }

            if (maxScoreA[right] <= dish[i][A]) {
                continue;
            }

            int totalScore = maxScoreA[right] + dish[i][B]; // 현재 종합 점수 == A 최대 점수 + 현재 B 점수
            maxTotalScore = Math.max(maxTotalScore, totalScore);
        }

        // 출력
        System.out.println(maxTotalScore);
    }


    // 이분 탐색: 남은 시간 내에 선택 가능한 요리 인덱스 범위 탐색
    static int binarySearch(int timeLimit) {
        int left = 0;
        int right = N - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (dish[mid][T] <= timeLimit) { // 요리 가능
                left = mid + 1;
            } else { // 요리 불가능
                right = mid - 1;
            }
        }

        return right;
    }
}
