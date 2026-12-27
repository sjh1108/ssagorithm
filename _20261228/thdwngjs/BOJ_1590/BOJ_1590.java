package BOJ_1590;

import java.io.*;
import java.util.*;

class Main {
    private static int N, T;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        T = Integer.parseInt(st.nextToken());

        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());

            int S = Integer.parseInt(st.nextToken());
            int I = Integer.parseInt(st.nextToken());
            int C = Integer.parseInt(st.nextToken());

            for(int j = 0; j < C; j++){
                list.add(S + (j * I));
            }
        }
        Collections.sort(list);
        int left = 0;
        int right = list.size();

        int min = Integer.MAX_VALUE;
        while(left < right){
            int mid = left + (right - left) / 2;

            int arrive = list.get(mid);
            if(arrive < T){
                left = mid + 1;
            } else{
                min = Math.min(min, arrive - T);
                right = mid;
            }
        }
        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }
}