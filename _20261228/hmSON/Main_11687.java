package silver_1;

import java.io.*;
import java.util.*;

public class Main_11687 {

    /*
     * 자료구조 및 알고리즘 : 수학, 정수론, 이분 탐색
     *
     * 곱연산에서 10을 만들려면 반드시 2와 5가 하나씩 필요하다.
     * 따라서 곱연산에 포함된 모든 2와 5의 개수 중 더 작은 쪽이 끝자리 0의 개수이다.
     * 팩토리얼은 1~N을 모두 곱하는 연산이므로, 짝수를 곱할 때마다 반드시 등장하는 2의 개수가 항상 5의 개수보다 많다.
     * 따라서 팩토리얼 연산에서 끝자리 0의 개수는 곧 5의 개수이다.
     *
     * 또한 끝자리 0의 개수는 5가 추가될 때마다 최소 1개씩 반드시 증가하는 단조 증가 성격을 가진다.
     * 따라서 끝자리 0의 개수가 M일 때, N은 5*M 이하인 자연수 중 하나라고 유추할 수 있으며,
     * N에 임의의 값을 대입했을 때의 5의 개수에 따라 다음 탐색 범위를 좁혀나갈 수 있게 된다.
     * (예를 들어, M = 10인데 N에 25를 대입하면 5의 개수는 6개이므로 N은 25보다 큰 숫자이다.)
     * 조건에 부합하는 N이 없을 수 있다. 24 -> 25로 넘어갈 때 끝자리 0의 개수도 4 -> 6이 되어 끝자리 0의 개수가 5인 N!은 없다.
     */

    static final int ZERO_FACTOR = 5;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int cntZero = Integer.parseInt(br.readLine());
        int lo = 0, hi = cntZero * ZERO_FACTOR;

        int res = -1;
        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cntFive = getCntFive(mid);

            if(cntFive == cntZero) res = mid;

            if(cntFive < cntZero) lo = mid + 1;
            else hi = mid - 1;
        }

        System.out.println(res);
    }

    static int getCntFive(int val) {
        int cnt = 0;
        while(val > 0) {
            val /= ZERO_FACTOR;
            cnt += val;
        }

        return cnt;
    }

}