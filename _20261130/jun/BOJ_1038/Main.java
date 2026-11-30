package _20261130.jun.BOJ_1038;

import java.io.*;
import java.util.*;

// BOJ_1038 감소하는 수
// BFS
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        // 한 자리 수는 모두 감소하는 수
        // 0은 0번째 감소하는 수이고, 1은 1번째 감소하는 수
        // 오르차순 큐 추가
        Queue<Long> queue = new ArrayDeque<>();
        for (long i = 0; i <= 9; i++) {
            queue.offer(i);
        }

        int count = 0;
        while (!queue.isEmpty()) {
            long cur = queue.poll();

            if (count == N) {
                System.out.println(cur);
                return;
            }
            count++;

            // 마지막 자릿수 보다 작은 숫자만 뒤에 붙일 수 있음
            long last = cur % 10;
            // 오르차순 큐 추가
            for (int num = 0; num < last; num++) {
                queue.offer((cur * 10) + num);
            }
        }

        // N번째 감소하는 수가 없다면 -1을 출력
        System.out.println(-1);
    }
}
