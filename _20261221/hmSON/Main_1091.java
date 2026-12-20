package gold_4;

import java.io.*;
import java.util.*;

public class Main_1091 {

    /*
     * 자료구조 및 알고리즘 : 구현, 시뮬레이션
     *
     * 수열 P는 각 번호(0 ~ N-1)를 가진 카드가 몇 번 플레이어에게 가야 하는가?
     * 수열 S는 1회 셔플 시 각 위치의 카드가 몇 번째 위치로 이동하는가?
     * 동일한 방식으로 섞기 때문에 반드시 원상태로 돌아오는 턴이 존재함
     * 따라서 초기 카드 상태와 현재 카드 상태를 매 턴 비교하여 원상복구된 경우 -1을 출력하면 됨
     * -> 미리 카드 순환 묶음을 파악해서 최소공배수를 구해두는 방법도 있음
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] dealt = new int[n], shuffled = new int[n], cur = new int[n], def = new int[n];
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            dealt[i] = Integer.parseInt(st1.nextToken());
            shuffled[i] = Integer.parseInt(st2.nextToken());
            cur[i] = i;
            def[i] = i;
        }

        int turn = 0;
        int[] next = new int[n];
        while(true) {
            boolean flag = true;
            for(int i=0; i<n; i++) {
                int cardIdx = cur[i];
                if(i%3 == dealt[cardIdx]) continue;

                flag = false;
                break;
            }

            if(flag) break;

            for(int i=0; i<n; i++) {
                next[shuffled[i]] = cur[i];
            }
            int[] temp = cur; cur = next; next = temp;

            if(Arrays.equals(def, cur)) {
                System.out.println(-1);
                return;
            }

            turn++;
        }

        System.out.println(turn);
    }

}