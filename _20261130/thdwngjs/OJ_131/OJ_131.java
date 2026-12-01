package _20261130.thdwngjs.OJ_131;

import java.io.*;
import java.util.*;

class Main {
  private static final long MOD = 1_000_000_007L;

  public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    int L = Integer.parseInt(st.nextToken());
    int D = Integer.parseInt(st.nextToken());

    if(L == 1 || D == 0){
      System.out.println(9);
      return;
    }

    long[] DP = new long[10];
    for(int i = 1; i < 10; i++) DP[i] = 1;

    long[] next = new long[10];
    for(int step = 1; step < L; step++){

      for(int d = 0; d < 10; d++){
        if(DP[d] == 0) continue;

        for(int p = Math.max(0, d - D); p <= Math.min(9, d + D); p++){
          next[p] += DP[d];
        }
      }

      for(int i = 0; i < 10; i++){
        DP[i] = next[i] % MOD;
        next[i] = 0;
      }
    }

    long ans = 0;
    for(long x: DP) ans += x;
    System.out.println(ans % MOD);
  }
}
