package _20261214.thdwngjs.selection.BOJ_6146;

import java.io.*;
import java.util.*;

class Main{
	public static void main(String[] args) throws IOException{
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st = new StringTokenizer(br.readLine());
	    
	    int X = Integer.parseInt(st.nextToken());
	    int Y = Integer.parseInt(st.nextToken());
	    int N = Integer.parseInt(st.nextToken());
	    
	    boolean[][] map = new boolean[1002][1002];
	    for(int i = 0; i < N; i++){
	        st = new StringTokenizer(br.readLine());
	        
	        int a = Integer.parseInt(st.nextToken());
	        int b = Integer.parseInt(st.nextToken());
	        
	        map[a + 500][b + 500] = true;
	    }
	    
	    Queue<int[]> q = new ArrayDeque<>();
	    q.add(new int[]{X + 500, Y + 500, 0});
	    
	    int[] dx = {-1, 0, 1, 0};
	    int[] dy = {0, -1, 0, 1};
	    while(!q.isEmpty()){
	        int[] cur = q.poll();
	        int x = cur[0];
	        int y = cur[1];
	        
	        if(x == 500 && y == 500){
	            System.out.println(cur[2]);
	            return;
	        }
	        
	        for(int d = 0; d < 4; d++){
	            int nx = x + dx[d];
	            int ny = y + dy[d];
	            
	            if(nx < 0 || nx >= 1002 || ny < 0 || ny >= 1002 || map[nx][ny]) continue;
	            map[nx][ny] = true;
	            q.add(new int[]{nx, ny, cur[2] + 1});
	        }
	    }
	}
}

