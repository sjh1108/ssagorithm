# [BOJ] 14503_로봇 청소기 / 골드 5 
## 문제 해석
단순 구현 문제
* 북 : 0 / 동 : 1 / 남 : 2 / 서 : 3 으로 표시되는 격자 평면에서<br>
    로봇 청소기를 규칙에 맞게 이동시키며 청소한 양을 연산하는 것

현재 위치와 현재 청소기가 바라 보는 방향이 입력으로 주어짐 <br>
로봇 청소기의 초기 위치는 청소되지 않은 구역(임의로 $B$라고 정의함)에 배치됨<br>

초기 위치에서 다음 순서대로 청소를 실시하며, 청소한 구역의 갯수를 연산하는 문제

### 규칙
1. 현재 위치가 $B$라면 청소를 실시함
2. 현재 위치 주변 사방향에 $B$가 존재하지 않는 경우 후진함<br>
    * 후진한 이후 1번으로 돌아감
    * 후진이 불가능한 경우 정지함
3. 주변 사방향에 $B$가 존재하는 경우<br>
    1. 반시계 방향으로 회전함
    2. 바라보는 방향을 기준으로 앞 칸이 $B$인 경우 전진함
    3. 1번으로 돌아감 

## 풀이
우선 2번 규칙과 3번 규칙은 반대로 시행해도 될 것으로 보임<br>
우선 3번 규칙대로 수행하고, 이동하지 않았다면 1바퀴를 돌았다는 뜻이기에 <br>
주변에 $B$가 없는 것으로 판단 가능함

그럼 다음과 같이 풀이하면 될 것으로 보임
1. 현재 위치가 $B$라면 청소
2. 반시계 방향으로 회전하며 전방에 $B$인 경우 전진 후 다음 루프로
3. 1바퀴 회전 후 전진하지 않았다면 후진 후 다음 루프로
4. 후진 불가능한 경우 정지

### 청소
```java
void clean(int x, int y){
    map[x][y] = -1;
    cnt++;
}
```

### 회전 후 전진
```java
for(int i = 1; i <= 4; i++){
    d = (d + 3) % 4;
    
    int nx = x + dx[d];
    int ny = y + dy[d];

    if(isNotMovable(nx, ny)) continue;
    // 전방이 B인 경우
    if(isDirty(nx, ny)){
        x = nx;
        y = ny;

        continue cleaningLoop;
    }
}
```

### 1바퀴 회전 후 후진, 후진 불가시 종료
```java
int nx = x - dx[d];
int ny = y - dy[d];

// 후진이 불가능한 경우
if(isNotMovable(nx, ny)) break;
x = nx;
y = ny;
```

## 구현 노트
방향 배열 선언 시 처음 주어지는 방향을 간과하고 선언함<br>
처음 선언할 때는 고려했으나,
<br> 코드 작성 중 방향 변경을 용이하게 하게 하기 위해 초기에 잘 설정했던 배열을 변경함

## 전체 코드
```java
import java.io.*;
import java.util.*;

class Main {
    private static int N, M;
    
    private static int x, y, d;
    private static int cnt;
    private static int[] dx = {-1, 0, 1, 0};
    private static int[] dy = {0, 1, 0, -1};

    private static int[][] map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        x = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());
        
        map = new int[N][M];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        cleaningLoop:
        while(true){
            // 현재 칸 청소
            if(isDirty(x, y)){
                clean(x, y);
            }

            // 반시계 방향으로 회전하며 청소되지 않은 빈 칸 찾기
            for(int i = 1; i <= 4; i++){
                d = (d + 3) % 4;
                
                int nx = x + dx[d];
                int ny = y + dy[d];

                if(isNotMovable(nx, ny)) continue;

                if(isDirty(nx, ny)){
                    x = nx;
                    y = ny;

                    continue cleaningLoop;
                }
            }

            // 회전 중 빈칸 없는 경우 후진, 후진 불가 시 정지
            int nx = x - dx[d];
            int ny = y - dy[d];

            if(isNotMovable(nx, ny)) break;
            x = nx;
            y = ny;
        }

        System.out.println(cnt);
    }

    private static boolean isDirty(int x, int y){
        return map[x][y] == 0;
    }

    private static void clean(int x, int y){
        map[x][y] = -1;
        cnt++;
    }

    private static boolean isNotMovable(int x, int y){
        return x < 0 || x >= N || y < 0 || y >= M || map[x][y] == 1;
    }
}
```