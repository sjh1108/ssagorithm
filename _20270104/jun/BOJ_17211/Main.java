package _20270104.jun.BOJ_17211;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int state =  Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        double goodToGood =  Double.parseDouble(st.nextToken()); // 좋은 날 -> 좋은 날 확률
        double goodToBad =  Double.parseDouble(st.nextToken());  // 좋은 날 -> 싫은 날 확률
        double badToGood = Double.parseDouble(st.nextToken());   // 싫은 날 -> 좋은 날 확률
        double badToBad = Double.parseDouble(st.nextToken());    // 싫은 날 -> 싫은 날 확률

        double good = 0.0; // N일 뒤 좋은 날일 확률
        double bad = 0.0;  // N일 뒤 싫은 날일 확률

        // 현재 기분 초기화
        if (state == 0) {
            good = 1.0;
        } else {
            bad = 1.0;
        }

        // DP
        for (int i = 0; i < N; i++) {
            double nextGood = (good * goodToGood) + (bad * badToGood);
            double nextBad = (bad * badToBad) + (good * goodToBad);

            good = nextGood;
            bad = nextBad;
        }

        // 절대 오차는 10^0까지 허용한다.
        System.out.println((int)(good * 1000));
        System.out.println((int)(bad * 1000));
    }
}
