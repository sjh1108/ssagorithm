package _20261221.jun.BOJ_1091;

import java.io.*;
import java.util.*;

/**
 * BOJ_1091 카드 섞기
 * 골드4, 구현, 시뮬레이션
 * 38976 KB, 141 ms
  */
public class Main {

    static int N;
    static int[] P; // 각 카드가 어떤 플레이어에게 가야 하는지에 대한 정보
    static int[] S; // 카드를 한 번 섞을 때 주어진 방법 == 카드 위치 이동 규칙
    static int[] cardCur; // 현재 카드 배치

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        P = new int[N];
        S = new int[N];
        cardCur = new int[N];

        // 입력
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            P[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            S[i] = Integer.parseInt(st.nextToken());
        }


        // 카드 초기 위치 설정
        int[] cardInit = new int[N]; // 최초 카드 배치
        for (int i = 0; i < N; i++) {
            cardInit[i] = i;
            cardCur[i] = i;
        }

        int count = 0; // 카드 섞은 횟수

        // 시뮬레이션
        while (!check()) {
            shuffle();
            count++;

            // 최초 카드 배치로 돌아온 경우 == 무한반복 == 불가능
            if (Arrays.equals(cardInit, cardCur)) {
                count = -1;
                break;
            }
        }

        // 출력
        System.out.println(count);
    }

    // 각 카드가 지정된 플레이어에게 전달되는지 확인
    static boolean check() {
        for (int i = 0; i < N; i++) {
            if (P[cardCur[i]] != (i % 3)) {
                return false;
            }
        }

        return true;
    }

    // 카드 섞기
    static void shuffle() {
        int[] temp = new int[N];

        // i번째 위치의 카드를 S[i]번째 위치로 이동
        for (int i = 0; i < N; i++) {
            temp[S[i]] = cardCur[i];
        }

        cardCur = temp;
    }
}