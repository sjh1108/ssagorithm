package silver_3;

import java.io.*;
import java.util.*;

public class Main_17393 {

    /*
     * 자료구조 및 알고리즘 : 이분 탐색
     *
     * 점도지수는 반드시 오름차순으로 주어짐을 보장한다
     * 따라서 각 칸 x에 서 있을 때 구간 [x+1, N]을 탐색하여 잉크지수 A[x] 이하인 마지막 값의 위치를 찾는다
     * 점도지수 배열 B[x]의 오름차순이 보장되므로 이분 탐색을 적용할 수 있다
     */

    static int n;
    static long[] viscosity;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        // 잉크지수
        long[] inks = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            inks[i] = Long.parseLong(st.nextToken());
        }

        // 점도지수
        viscosity = new long[n];
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            viscosity[i] = Long.parseLong(st.nextToken());
        }

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++) {
            // 점도지수가 현재 위치의 잉크지수 이하인 마지막 위치 인덱스 반환
            // 없는 경우 현재 위치(i) 반환
            int lastIdx = binarySearch(i+1, inks[i]);

            sb.append(lastIdx - i).append(" ");
        }

        System.out.println(sb);
    }

    // 이분 탐색
    // 점도지수가 ink값 이하인 마지막 위치 인덱스 반환
    static int binarySearch(int left, long ink) {
        int right = n-1;

        while(left <= right) {
            int mid = left + (right - left) / 2;
            if(viscosity[mid] <= ink) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }

}
