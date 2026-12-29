package _20261228.thdwngjs.BOJ_21315;

import java.io.*;
import java.util.*;

class Main {
    private static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        N = Integer.parseInt(br.readLine());
        
        int[] origin = new int[N];
        for(int i = 0; i < N; i++){
            origin[i] = i+1;
        }

        int[] target = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            target[i] = Integer.parseInt(st.nextToken());
        }

        // K 최대값 연산
        int maxK = (int)(Math.log(N) / Math.log(2));

        // 1~maxK 범위에서 완탐
        for(int i = 1; i <= maxK; i++){
            int[] first = shuffle(origin, 1 << i, N);

            for(int j = 1; j <= maxK; j++){
                int[] second = shuffle(first, 1 << j, N);

                if(check(second, target)){
                    System.out.println(i + " " + j);
                    return;
                }
            }
        }
    }

    private static int[] shuffle(int[] arr, int t, int limit){
        int[] result = new int[N];

        // 2^(K-i+1) 범위 올리기
        System.arraycopy(arr, limit - t, result, 0, t);
            
        // 올리고 남은 뭉치 채우기
        System.arraycopy(arr, 0, result, t, limit - t);
        // 원래 뭉치 채우기
        System.arraycopy(arr, limit, result, limit, N - limit);


        if(t > 1){
            result = shuffle(result, t >> 1, t);
        }

        return result;
    }

    private static boolean check(int[] shuffle, int[] target){
        for(int i = 0; i < N; i++){
            if(shuffle[i] != target[i]) return false;
        }

        return true;
    }
}