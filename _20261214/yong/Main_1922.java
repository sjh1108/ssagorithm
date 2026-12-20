import java.util.*;
import java.io.*;
public class Main_1922 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        List<Edge>[] graph = new ArrayList[N + 1];
        for(int i = 1; i <= N; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i = 0; i < M; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());
            graph[from].add(new Edge(to, cost));
            graph[to].add(new Edge(from, cost));
        }

        boolean[] visited = new boolean[N + 1];
        PriorityQueue<Edge> pq = new PriorityQueue<>(
            Comparator.comparingInt(edge -> edge.cost)
        );

        int connected = 0;
        int totalCost = 0; // 10000 * N - 1
        pq.offer(new Edge(1, 0));

        while(connected < N){
            Edge cur = pq.poll();

            if(visited[cur.to]) continue;

            visited[cur.to] = true;
            connected += 1;
            totalCost += cur.cost;

            for(Edge next : graph[cur.to]){
                if(visited[next.to]) continue;
                pq.offer(new Edge(next.to, next.cost));
            }
        }
        System.out.println(totalCost);
    }

    public static class Edge{
        int to;
        int cost;
        Edge(int to, int cost){
            this.to = to;
            this.cost = cost;
        }
    }
}
