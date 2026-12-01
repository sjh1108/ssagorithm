import java.io.*;
import java.util.*;

public class Main {

    /*
     * 자료구조 및 알고리즘 : DP
     *
     * dp[i][j] : (i+1)자리 번호 중 마지막 자리가 j인 부드러운 번호의 수
     * 다음 자리 j 앞에는 j와의 차가 D 이하인 숫자만 올 수 있으므로
     * -> dp[i][j] = Σ dp[i-1][k]  (max(j-D, 0) ≤ k ≤ min(j+D, 9))
     * 답은 마지막 자리의 모든 경우를 합한 값
     */

    static final int MOD = 1_000_000_007;
    static int[] min, max; // 숫자 j 앞에 올 수 있는 숫자의 범위

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int l = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        // 모든 자리가 같은 숫자여야 하므로 1~9로 이루어진 9개뿐, 불필요한 계산 생략
        if(d == 0) {
            System.out.println(9);
            return;
        }

        // 숫자별 이웃 가능 범위를 미리 계산 (0~9 경계 처리)
        min = new int[10];
        max = new int[10];
        for(int i=0; i<10; i++) {
            min[i] = Math.max(i - d, 0);
            max[i] = Math.min(i + d, 9);
        }

        // 첫 자리는 0 불가
        int[][] dp = new int[l][10];
        for(int i=1; i<10; i++) {
            dp[0][i] = 1;
        }

        for(int i=1; i<l; i++) {
            for(int j=0; j<10; j++) {
                for(int k=min[j]; k<=max[j]; k++) {
                    dp[i][j] = (dp[i][j] + dp[i-1][k]) % MOD;
                }
            }
        }

        int sum = 0;
        for(int i=0; i<10; i++) {
            sum = (sum + dp[l-1][i]) % MOD;
        }

        System.out.println(sum);
    }

}