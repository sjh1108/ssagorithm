import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());
        int[] P = new int[N];
        int[] S = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            P[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            S[i] = Integer.parseInt(st.nextToken());
        }

        // N은 카드 갯수, P 카드별 최종 목적지, S 한번 섞을 때 위치 이동 규칙

        int[] card = new int[N];
        for (int i = 0; i < N; i++) {
            card[i] = i; // i번 위치에 i카드가 있다.
        }

        // i번 위치에 i번 카드가 있다.

        int cnt = 0; // 카드를 몇 번 섞었나 세기.

        int[] initial = card.clone();
        // 처음 카드 위치를 복사, clone으로 별도 배열을 만듦.

        // while 내에 들어오면 전부 맞는다 가정하고
        // 다르면 검사를 멈추고, 즉, 하나라도 틀리면 멈춤. 어차피 다름. 다음 셔플로 가기.
        while (true) {
            boolean ok = true;
            for (int i = 0; i < N; i++) {
                if (P[card[i]] != i % 3) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                System.out.println(cnt);
                return;
            }

            // 한 번 섞은뒤 새 배치.
            // i번 위치에 있는 카드를 한 번 섞인 결과가 next로 옮김.
            int[] next = new int[N];
            for (int i = 0; i < N; i++) {
                next[S[i]] = card[i];
            }

            card = next; // 참조 대입
            cnt++;

            if (Arrays.equals(card, initial)) {
                System.out.println(-1);
                return;
            }
        }
    }
}

// [풀이전략]
// 아직 한 번도 섞지 않은 상태부터 확인한다.
// 모든 카드가 목표 플레이어에게 가면 현재 섞은 횟수가 최솟값이다.
// 목표 배치가 아니면 같은 규칙으로 한 번 더 섞는다.
// 처음 배치로 돌아오면 이후에도 같은 배치만 반복되므로 -1을 출력한다.

// [구현 순서]
// 1. 카드 수 N, 목표 플레이어 배열 P, 이동 규칙 배열 S를 입력받는다.
// 2. card[i] = i로 초기 배치를 만들고, 비교용으로 initial에 복사한다.
// 3. 각 위치 i에서 P[card[i]](목표 플레이어)와 i % 3(실제 플레이어)을 비교한다.
// 전부 같으면 cnt를 출력하고 끝낸다.
// 4. 다르면 next[S[i]] = card[i]로 한 번 섞고, card = next로 바꾼 뒤 cnt를 1 늘린다.
// 5. card가 initial과 같으면 -1을 출력하고, 아니면 3번으로 돌아간다.