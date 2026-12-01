package _20261130.thdwngjs.OJ_132;

import java.io.*;
import java.util.*;

class Main {
  public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    char[] N = st.nextToken().toCharArray();
    int len = N.length;
    int S = Integer.parseInt(st.nextToken());

    if(S > 9 * len){
      System.out.println(0);
      return;
    }

    long[][] dp = new long[len+1][S+1];
    dp[len][0] = 1;
    for(int i = len-1; i >= 0; i--){
      for(int j = 0; j <= S; j++){
        long v = 0;

        for(int k = 0; k <= 9 && k <= j; k++){
          v += dp[i+1][j-k];
        }

        dp[i][j] = v;
      }
    }

    long ans = 0;
    int s = S;
    boolean flag = true;
    for(int i = 0; i < len; i++){
      int limit = N[i] - '0';

      for(int j = 0; j < limit; j++){
        if(s - j >= 0) ans += dp[i+1][s-j];
      }
      s -= limit;
      if(s < 0) {
        flag = false;
        break;
      }
    }

    if(flag && s == 0) ans++;
    System.out.println(ans);
  }
}
