package _20270104.jun.BOJ_13301;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        long dp1 = 4; // 1 개의 타일이 구성하는 직사각형의 둘레
        long dp2 = 6; // 2 개의 타일이 구성하는 직사각형의 둘레

        // DP
        long dpN = dp2; // N 개의 타일이 구성하는 직사각형의 둘레
        for (int i = 3; i <= N; i++) {
            dpN = dp1 + dp2;
            dp1 = dp2;
            dp2 = dpN;
        }

        System.out.println(N == 1 ? dp1 : dpN);
    }
}
