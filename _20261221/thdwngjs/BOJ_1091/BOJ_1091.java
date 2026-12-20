package _20261221.thdwngjs.BOJ_1091;

import java.io.*;
import java.util.*;

class Main {
    private static int N;

    private static int[] P, S;
    private static int[] card, original;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        P = new int[N];
        S = new int[N];
        card = new int[N];
        original = new int[N];

        StringTokenizer stP = new StringTokenizer(br.readLine());
        StringTokenizer stS = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            P[i] = Integer.parseInt(stP.nextToken());
            S[i] = Integer.parseInt(stS.nextToken());

            card[i] = i;
            original[i] = i;
        }

        int cnt = 0;
        while(!isMatched()){
            if(cnt > 0 && Arrays.equals(card, original)){
                System.out.println(-1);
                return;
            }

            shuffle();
            cnt++;
        }
        System.out.println(cnt);
    }

    private static boolean isMatched(){
        for(int i = 0; i < N; i++){
            if(P[card[i]] != (i % 3)) return false;
        }

        return true;
    }

    private static void shuffle(){
        int[] next = new int[N];

        for(int i = 0; i < N; i++){
            next[S[i]] = card[i];
        }

        card = next;
    }
}