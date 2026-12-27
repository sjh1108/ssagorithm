package BOJ_19592;

import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        while(T-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());
            int X = Integer.parseInt(st.nextToken());
            int Y = Integer.parseInt(st.nextToken());

            int[] V = new int[N];
            double minOrderTime = Double.MAX_VALUE;
            
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < N; i++){
                V[i] = Integer.parseInt(st.nextToken());
                if(i < N-1){
                    double time = (double)X / V[i];
                    if(time < minOrderTime){
                        minOrderTime = time;
                    }
                }
            }

            int mySpeed = V[N-1];
            double noBoosterTime = (double) X / mySpeed;

            if(noBoosterTime < minOrderTime){
                sb.append(0);
                sb.append('\n');
                continue;
            }

            double maxBoosterTime = 1.0 + (double)(X - Y) / mySpeed;
            if(maxBoosterTime >= minOrderTime){
                sb.append(-1);
                sb.append('\n');
                continue;
            }

            int lo = 1;
            int hi = Y;
            while(lo < hi){
                int mid = lo + (hi - lo) / 2;
                double time = 1.0 + (double)(X - mid) / mySpeed;

                if(time < minOrderTime){
                    hi = mid;
                } else{
                    lo = mid + 1;
                }
            }
            
            sb.append(lo);
            sb.append('\n');
        }

        System.out.print(sb);
    }
}