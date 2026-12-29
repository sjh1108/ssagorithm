package gold_3;

import java.io.*;
import java.util.*;

public class Main_15976 {

    /*
     * 자료구조 및 알고리즘 : 누적합, 이분 탐색
     *
     * 각 XCorr 연산을 직접 하는 행위는 배열 크기에 의해 시간 초과 유발
     * 따라서 배열 Y는 누적합을 기록하여 구간합을 단기 조회로 처리
     * S(a, b) 연산시 배열 X의 각 값에 대해 [i+a, i+b] 구간합을 곱하고 그 결과들을 전부 더하면 결과는 동일
     * 각 배열마다 0이 아닌 값의 개수만 주어지기 때문에 배열 크기는 입력값으로 알 수 없음
     * 누적합 기록 과정까지는 문제 없으나, [i+a, i+b] 구간합을 구할 때 해당 범위 안에 포함되는 양 끝 인덱스를 찾아야 함
     * N, M의 범위 자체가 최대 300,000이지만, 배열의 각 수는 인덱스 오름차순이므로 정렬이 보장되어 이분 탐색을 적용할 수 있음
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int x = Integer.parseInt(br.readLine());
        int[] idxX = new int[x], valX = new int[x];

        for(int i=0; i<x; i++) {
            st = new StringTokenizer(br.readLine());
            idxX[i] = Integer.parseInt(st.nextToken());
            valX[i] = Integer.parseInt(st.nextToken());
        }

        int y = Integer.parseInt(br.readLine());
        int[] idxY = new int[y], valY = new int[y];

        for(int i=0; i<y; i++) {
            st = new StringTokenizer(br.readLine());
            idxY[i] = Integer.parseInt(st.nextToken());
            valY[i] = Integer.parseInt(st.nextToken());
        }

        // 배열 Y에 대해 누적합 적용
        for(int i=1; i<y; i++) valY[i] += valY[i-1];

        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());

        long total = 0;
        for(int i=0; i<x; i++) {
            int idx = idxX[i];
            int left = getLeftIdx(idx+a, 0, y-1, idxY);
            int right = getRightIdx(idx+b, 0, y-1, idxY);
            if(left > right) continue;

            total += (long)valX[i] * (valY[right] - (left == 0 ? 0 : valY[left-1]));
        }

        System.out.println(total);
    }

    static int getLeftIdx(int idx, int lo, int hi, int[] idxY) {
        int res = hi + 1;

        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if(idxY[mid] >= idx) {
                res = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return res;
    }

    static int getRightIdx(int idx, int lo, int hi, int[] idxY) {
        int res = -1;

        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if(idxY[mid] <= idx) {
                res = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return res;
    }

}
