import java.io.*;
import java.util.*;

public class Main {

    /*
     * 자료구조 및 알고리즘 : DP, 자릿수 DP, 슬라이딩 윈도우
     *
     * N 이하의 수 중 자릿수 합이 target인 수의 개수를 구해야 함
     * N이 최대 10^18이라 하나씩 확인은 불가능 -> 자릿수 단위로 개수를 셈
     *
     * dp[i][s] : 앞자리 0을 허용한 i자리 수 중 자릿수 합이 s인 수의 개수
     * -> dp[i][s] = dp[i-1][s] + dp[i-1][s-1] + ... + dp[i-1][s-9]
     * -> 직전 행의 연속한 10칸 합이므로 슬라이딩 윈도우로 O(1)에 갱신
     *
     * 이후 N의 각 자리를 앞에서부터 보며
     * - 그 자리에 N보다 작은 숫자 j를 두면 뒤는 자유 -> dp[남은 자리 수][target - j] 를 더함
     * - N과 같은 숫자를 두면 다음 자리로 넘어가며 남은 합에서 그 숫자를 뺌
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        char[] num = st.nextToken().toCharArray();
        int target = Integer.parseInt(st.nextToken());
        int len = num.length;

        // 19자리까지 가면 개수가 int 범위를 넘으므로 long
        long[][] dp = new long[len+1][target+1];
        for(int i=0; i<=Math.min(target, 9); i++) {
            dp[1][i] = 1; // 한 자리 수는 합 0~9가 각각 하나씩
        }

        int left, right;
        long sum; // 윈도우 합
        for(int i=2; i<=len; i++) {
            left = 0; right = 0; sum = 0;

            while(right <= target) {
                sum += dp[i-1][right];
                if(right >= left + 10) {
                    sum -= dp[i-1][left++]; // 윈도우 크기 10 유지
                }

                // 만들 수 있는 최대 합을 넘어서면 이후도 전부 0
                if(sum == 0) break;

                dp[i][right] = sum;
                right++;
            }
        }

        // 여기서부터 sum은 정답 누적용으로 재사용
        sum = 0;
        for(int i=0; i<len-1; i++) {
            int n = num[i] - '0';

            / 이 자리에 n보다 작은 j를 두면 남은 자리는 자유롭게 채울 수 있음
            for(int j=0; j<n; j++) {
                if(j > target) break; // 남은 합보다 큰 숫자는 둘 수 없음
                sum += dp[len-i-1][target-j];
            }

            // n을 그대로 두고 다음 자리로
            target -= n;
            if(target < 0) break; // 남은 합이 음수면 더 만들 수 없음
        }

        // 마지막 자리는 0~num[len-1] 중 남은 합과 같은 숫자 하나만 가능 (N 자신 포함)
        if(target >= 0 && target <= num[len-1] - '0') sum++;

        System.out.println(sum);
    }

}