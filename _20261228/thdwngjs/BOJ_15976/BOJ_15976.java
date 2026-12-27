package BOJ_15976;

import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());

        int[] xIdx = new int[N];
        long[] xVal = new long[N];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            xIdx[i] = Integer.parseInt(st.nextToken());
            xVal[i] = Long.parseLong(st.nextToken());
        }

        int M = Integer.parseInt(br.readLine());

        int[] yIdx = new int[M];
        long[] sum = new long[M+1];
        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            yIdx[i] = Integer.parseInt(st.nextToken());
            long val = Long.parseLong(st.nextToken());
            sum[i+1] = sum[i] + val;
        }

        long a = Long.parseLong(br.readLine());
        long b = Long.parseLong(br.readLine());

        long ans = 0;
        for(int i = 0; i < N; i++){
            long leftTarget = xIdx[i] + a;
            long rightTarget = xIdx[i] + b;

            int left = lowerBound(yIdx, leftTarget);
            int right = upperBound(yIdx, rightTarget);

            if(left < right){
                ans += xVal[i] * (sum[right] - sum[left]);
            }
        }

        System.out.println(ans);
    }

    private static int lowerBound(int[] arr, long target){
        int lo = 0;
        int hi = arr.length;

        while(lo < hi){
            int mid = (lo + hi) >>> 1;
            if (arr[mid] >= target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private static int upperBound(int[] arr, long target){
        int lo = 0;
        int hi = arr.length;

        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (arr[mid] > target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }
}