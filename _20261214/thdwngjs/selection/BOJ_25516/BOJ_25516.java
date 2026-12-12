package _20261214.thdwngjs.selection.BOJ_25516;

import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        List<List<Integer>> tree = new ArrayList<>();
        for(int i = 0; i < N; i++){
            tree.add(new ArrayList<>());
        }

        for(int i = 0; i < N - 1; i++){
            st = new StringTokenizer(br.readLine());

            int p = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            tree.get(p).add(c);
        }

        st = new StringTokenizer(br.readLine());
        boolean[] apple = new boolean[N];
        for(int i = 0; i < N; i++){
            apple[i] = Integer.parseInt(st.nextToken()) == 1;
        }

        boolean[] visited = new boolean[N];

        Queue<Integer> q = new ArrayDeque<>();
        q.add(0);
        visited[0] = true;

        int cnt = 0;
        while(K-- >= 0){
            int size = q.size();

            while(size-- > 0){
                int cur = q.poll();
                if(apple[cur]) cnt++;

                for(int next: tree.get(cur)){
                    if(visited[next]) continue;

                    visited[next] = true;
                    q.add(next);
                }
            }
        }

        System.out.println(cnt);
    }
}