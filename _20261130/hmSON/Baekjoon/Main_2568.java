package platinum_5;

import java.io.*;
import java.util.*;

public class Main_2568 {

    /*
     * 자료구조 및 알고리즘 : LIS(이분 탐색), 역추적
     *
     * 남은 전깃줄이 서로 교차하지 않도록 잘라낼 최소 개수와 그 A 위치를 구해야 함
     * A 오름차순으로 볼 때 B도 오름차순이면 교차하지 않음
     * -> 남길 전깃줄 = B의 LIS, 잘라낼 개수 = n - LIS 길이
     *
     * A 위치가 최대 50만이고 겹치지 않으므로 lines[A] = B로 두고 A 순으로 순회해 정렬을 대체
     * lis는 길이만 보장하고 실제 수열이 아님
     * -> 각 전깃줄을 넣을 때 직전 칸의 A 위치를 prev에 기록하고, 끝에서부터 역추적해 LIS 구성원을 복원
     * -> 복원되지 않은 전깃줄의 A 위치를 오름차순으로 출력
     */

    static final int MAX = 500_001;
    static int[][] lis; // lis[k] = {길이 k+1 수열의 마지막 A 위치, B 위치}

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st;
        int[] lines = new int[MAX]; // lines[A] = B, A 위치 순회로 정렬 대체
        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            lines[a] = Integer.parseInt(st.nextToken());
        }

        int[] prev = new int[MAX]; // prev[A] = 수열에서 직전 전깃줄의 A 위치 (없으면 -1)
        int len = 0;
        lis = new int[n][2];

        for(int i=1; i<MAX; i++) {
            if(lines[i] == 0) continue; // 전깃줄 없는 위치
            int idx = binarySearch(0, len, lines[i]);

            prev[i] = idx > 0 ? lis[idx-1][0] : -1;

            lis[idx][0] = i;
            lis[idx][1] = lines[i];
            if(idx == len) len++;
        }

        // lis는 실제 수열이 아니므로 prev로 역추적해 LIS 구성원 표시
        int ptr = lis[len-1][0];
        boolean[] nonCrossed = new boolean[MAX];

        while(ptr != -1) {
            nonCrossed[ptr] = true;
            ptr = prev[ptr];
        }

        StringBuilder sb = new StringBuilder();
        sb.append(n - len).append("\n");

        // LIS에 속하지 않은 전깃줄 = 잘라낼 전깃줄 (A 오름차순)
        for(int i=1; i<MAX; i++) {
            if(lines[i] == 0) continue;
            if(!nonCrossed[i]) sb.append(i).append("\n");
        }

        System.out.print(sb);
    }

    // lis에서 x 이상인 첫 위치 반환
    static int binarySearch(int lo, int hi, int x) {
        while(lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if(x > lis[mid][1]) lo = mid + 1;
            else hi = mid;
        }

        return lo;
    }

}