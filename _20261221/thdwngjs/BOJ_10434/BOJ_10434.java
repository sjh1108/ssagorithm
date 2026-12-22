package _20261221.thdwngjs.BOJ_10434;

import java.io.*;
import java.util.*;

class Main {
    private static final int CAP = 10001;

    private static final boolean[] isNotPrime = new boolean[CAP];
    static{
        isNotPrime[0] = isNotPrime[1] = true;

        for(int i = 2; i * i < CAP; i++){
            if(!isNotPrime[i]){
                for(int j = i*i; j < CAP; j += i){
                    isNotPrime[j] = true;
                }
            }
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int P = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        while(P-- > 0){
            
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            sb.append(N + " ");
            sb.append(M + " ");

            if(isHappyPrime(M)){
                sb.append("YES");
            }
            else{
                sb.append("NO");
            }
            sb.append('\n');
        }

        System.out.println(sb);
    }

    private static boolean isHappyPrime(int M){
        if(isNotPrime[M]) return false;

        Set<Integer> set = new HashSet<>();

        while(M != 1 && !set.contains(M)){
            set.add(M);
            M = getSquareSum(M);
        }
        
        return M == 1;
    }

    private static int getSquareSum(int x){
        int sum = 0;

        while(x > 0){
            int digit = x % 10;
            sum += digit * digit;
            x /= 10;
        }

        return sum;
    }
}