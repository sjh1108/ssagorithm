package _20270104.jun.BOJ_14651;

import java.io.*;

public class Main {

    static final long MOD = 1_000_000_009L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        long dp1 = 0L; // 한 자릿수 3의 배수의 개수
        long dp2 = 2L; // 두 자릿수 3의 배수의 개수, 가독성
        long dpN = dp2; // N 자릿수 3의 배수의 개수, 초기화

        // DP
        for (int i = 3; i <= N; i++) {
            dpN = (dpN * 3) % MOD;
        }

        System.out.print(N == 1 ? dp1 : dpN);
    }
}
