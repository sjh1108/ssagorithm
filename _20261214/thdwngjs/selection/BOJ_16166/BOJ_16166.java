package _20261214.thdwngjs.selection.BOJ_16166;

import java.io.*;
import java.util.*;

class Main {
	private static final int OVER_TRANSFER = 10;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int N = Integer.parseInt(br.readLine());
		Map<Integer, Integer> stationCounter = new HashMap<>();
		List<List<Integer>> lineStation = new ArrayList<>();
		List<List<Integer>> stationLine = new ArrayList<>();

		for(int i = 0; i < N; i++) {
			lineStation.add(new ArrayList<>());
		}

		StringTokenizer st;
		int counter = 0;
		for(int line = 0; line < N; line++) {
			st = new StringTokenizer(br.readLine());

			int K = Integer.parseInt(st.nextToken());
			for(int i = 0; i < K; i++) {
				int station = Integer.parseInt(st.nextToken());

				if(!stationCounter.containsKey(station)) {
					stationCounter.put(station, counter++);
					stationLine.add(new ArrayList<>());
				}

				int id = stationCounter.get(station);
				lineStation.get(line).add(id);
				stationLine.get(id).add(line);
			}
		}

		int target = Integer.parseInt(br.readLine());
        // 출발지 혹은 목적지가 노선에 포함되지 않는 경우
		if(!stationCounter.containsKey(0) || !stationCounter.containsKey(target)) {
			System.out.println(-1);
			return;
		}

		int startId = stationCounter.get(0);
		int targetId = stationCounter.get(target);

        // 출발역과 목적역이 같은 경우
		if(startId == targetId) {
			System.out.println(0);
			return;
		}

		int total = counter;
		int[][] dist = new int[total][N];
		for(int[] arr: dist) {
			Arrays.fill(arr, OVER_TRANSFER);
		}

        // int[]{station id, line, trasnfers}
        Queue<int[]> q = new ArrayDeque<>();
        for(int startLine : stationLine.get(startId)){
            dist[startId][startLine] = 0;
            q.add(new int[]{startId, startLine, 0});
        }
        
        while(!q.isEmpty()){
            int[] cur = q.poll();
            
            int id = cur[0];
            int line = cur[1];
            int transfers = cur[2];
            
            // 최소 환승 횟수보다 많은 환승을 거쳐 도착한 경우
            if(transfers > dist[id][line]) continue;
            // 목적 역일 경우 종료
            if(id == targetId){
                System.out.println(transfers);
                return;
            }
            
            // 다음 역으로 이동하는 경우
            for(int nextStation : lineStation.get(line)){
                if(dist[nextStation][line] > transfers){
                    dist[nextStation][line] = transfers;
                    q.add(new int[]{nextStation, line, transfers});
                }
            }
            
            // 환승 하는 경우
            for(int nextLine : stationLine.get(id)){
                // 환승할 수 있는 노선이면서, 최소 환승 노선인 경우
                if(nextLine != line && dist[id][nextLine] > transfers + 1){
                    dist[id][nextLine] = transfers + 1;
                    q.add(new int[]{id, nextLine, transfers + 1});
                }
            }
        }
        
        System.out.println(-1);
	}
}
