import java.io.*;
import java.util.*;

/*
  카드를 섞는 방법이 주어지고, 얼마나 섞어야 모든카드가 목표 플레이어에게 배정되는지
 */
public class Main_1091 {
    // 플레이어 수를 상수로
    private static final int PLAYER_COUNT = 3;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] p = new int[n];
        int[] s = new int[n];

        int[] cards = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            p[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        // 카드 섞는 방법
        for (int i = 0; i < n; i++) {
            s[i] = Integer.parseInt(st.nextToken());
            cards[i] = i; // 초기 카드 세팅
        }

        int[] initialCards = cards.clone();
        int shuffleCount = 0;

        while (!isTargetReached(cards, p)) {
            cards = shuffle(cards, s);
            shuffleCount++;

            if (Arrays.equals(cards, initialCards)) {
                System.out.println(-1);
                return;
            }
        }
        System.out.println(shuffleCount);
    }

    // 카드 섞기(위치 변경)
    private static int[] shuffle(int[] cards, int[] s) {
        int[] shuffledCards = new int[cards.length];

        for (int i = 0; i < cards.length; i++) {
            shuffledCards[s[i]] = cards[i];
        }
        return shuffledCards;
    }

    // 모든 카드가 목표 플레이어에게 배정되는지 확인
    private static boolean isTargetReached(int[] cards, int[] p) {
        for (int i = 0; i < cards.length; i++) {
            if (p[cards[i]] != i % PLAYER_COUNT) {
                return false;
            }
        }
        return true;
    }
}