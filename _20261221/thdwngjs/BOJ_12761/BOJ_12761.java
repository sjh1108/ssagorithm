package _20261221.thdwngjs.BOJ_12761;

import java.io.*;
import java.util.*;

class Main {
    private static final int MAX_SIZE = 100_001;

    private static int[] minJump;
    private static Queue<int[]> q;

    public static void main(String[] args) throws IOException {
        minJump = new int[MAX_SIZE];
        Arrays.fill(minJump, MAX_SIZE);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        minJump[N] = 0;

        q = new ArrayDeque<>();
        q.add(new int[]{N, 0});

        while(!q.isEmpty()){
            int[] cur = q.poll();

            if(cur[0] == M){
                System.out.println(cur[1]);
                return;
            }

            int cnt = cur[1] + 1;
            // move +-1
            move(cnt, cur[0] + 1);
            move(cnt, cur[0] - 1);

            // move A
            move(cnt, cur[0] + A);
            move(cnt, cur[0] - A);

            // move B
            move(cnt, cur[0] + B);
            move(cnt, cur[0] - B);

            // jump A
            move(cnt, cur[0] * A);

            // jump B
            move(cnt, cur[0] * B);
        }
    }

    private static void move(int cnt, int nxt){
        if(isOut(nxt)) return;
        if(minJump[nxt] <= cnt) return;

        q.add(new int[]{nxt, cnt});
        minJump[nxt] = cnt;
    }

    private static boolean isOut(int x){
        return x < 0 || x >= MAX_SIZE;
    }
}