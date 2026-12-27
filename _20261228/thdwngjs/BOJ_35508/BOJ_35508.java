package BOJ_35508;

import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        // Time A B
        List<long[]> list = new ArrayList<>();

        long max = 0;
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());

            long T = Long.parseLong(st.nextToken());
            long A = Long.parseLong(st.nextToken());
            long B = Long.parseLong(st.nextToken());

            list.add(new long[]{T, A, B});
            max = Math.max(max, A+B);
        }

        Collections.sort(list, Comparator.comparing(o -> o[0]));

        int l = 0;
        long maxA = 0;
        long maxB = 0;

        for(int r = N-1; r >= 0; r--){
            while(l < N && list.get(l)[0] + list.get(r)[0] <= D){
                maxA = Math.max(maxA, list.get(l)[1]);
                maxB = Math.max(maxB, list.get(l)[2]);
                l++;
            }

            if(l > 0){
                max = Math.max(max, maxA + list.get(r)[2]);
                max = Math.max(max, list.get(r)[1] + maxB);
            }
        }

        System.out.println(max);
    }
}