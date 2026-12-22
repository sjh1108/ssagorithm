package silver_3;

import java.io.*;
import java.util.*;

public class Main_10434 {

    /*
     * 자료구조 및 알고리즘 : 구현, 시뮬레이션, 소수 판정
     *
     * 1차로 소수 판정을 하고, 2차로 행복한 소수인지 확인하기 위해 연산을 따라가야 함
     * 소수 판정은 에라토스테네스 체를 미리 만들어 걸러내고
     * 행복한 소수 판정은 자릿수 제곱 연산을 따라가면서 1을 만들거나, 같은 숫자를 재방문할 때까지 해야 할 것으로 보임
     */

    static final int MAX = 10000; // 각 TC마다 주어지는 수의 최대값

    public static void main(String[] args) throws Exception {
        // 에라토스테네스 체 -> 소수 판정 전처리
        boolean[] isPrime = new boolean[MAX+1];
        Arrays.fill(isPrime, 2, MAX+1, true);

        for(int i=2; i*i<=MAX; i++) {
            if(!isPrime[i]) continue;

            for(int j=i*i; j<=MAX; j+=i) {
                isPrime[j] = false;
            }
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine());

        // 테스트 케이스 번호를 이용한 방문 처리
        int[] visited = new int[MAX+1];

        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<q; i++) {
            st = new StringTokenizer(br.readLine());
            int idx = Integer.parseInt(st.nextToken());
            int val = Integer.parseInt(st.nextToken());
            sb.append(idx).append(" ").append(val).append(" ");

            // 소수 판정
            if(!isPrime[val]) {
                sb.append("NO\n");
                continue;
            }

            // 행복한 소수 검증
            // 1이 만들어지거나, 같은 수를 재방문할 때까지 진행
            int cur = val;
            while(cur != 1 && visited[cur] != i) {
                visited[cur] = i;
                cur = squareSum(cur);
            }

            sb.append(cur == 1 ? "YES" : "NO").append("\n");
        }

        System.out.print(sb);
    }

    // 자릿수 제곱의 합 연산 결과 반환
    static int squareSum(int x) {
        int sum = 0;
        while(x > 0) {
            int d = x % 10;
            sum += d * d;
            x /= 10;
        }
        return sum;
    }

}