package BOJ_17393;

import java.io.*;
import java.util.*;

class Main {
    private static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        N = Integer.parseInt(br.readLine());

        long[] A = new long[N];
        long[] B = new long[N];

        StringTokenizer stA = new StringTokenizer(br.readLine());
        StringTokenizer stB = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            A[i] = Long.parseLong(stA.nextToken());
            B[i] = Long.parseLong(stB.nextToken());
        }

        StringBuilder sb = new StringBuilder();
        
        for(int i = 0; i < N; i++){
            int res = binarySearch(B, A[i]);
            sb.append(res - i - 1);
            sb.append(' ');
        }

        System.out.println(sb);
    }

    private static int binarySearch(long[] arr, long target){
        int left = 0;
        int right = N;

        while(left < right){
            int mid = left + ((right - left) / 2);

            if(arr[mid] <= target){
                left = mid + 1;
            } else{
                right = mid;
            }
        }

        return left;
    }
}