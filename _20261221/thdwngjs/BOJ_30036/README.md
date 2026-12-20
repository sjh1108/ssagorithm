# [BOJ] 30036_INK / 골드 5 / 송주헌

## 문제 해석
이동, 잉크 충전, 점프(잉크 묻히기) 총 3개의 명령에 맞는 행동을 하도록 구현하는 문제
```java
char[] cmdLine = getCommandLine();
for(char cmd : cmdLine){
    if(cmd == 'j'){
        charge();
    } 
    else if(cmd == 'J'){
        jump();
    }
    else{
        move(cmd);
    }
}
```
각 명령에 맞는 함수 구현

### 함수 구현

#### 잉크 충전
```java
private static void charge(){
    m++;
}
```
static 변수 $m$에 +1 하는 함수
함수화 할 필요는 없으나, 가독성을 위해 구현하였음

#### 이동
```java
void move(char cmd){
    int d = getDirection(cmd);

    int nx = x + dx[d];
    int ny = y + dy[d];

    if(isMovable(nx, ny)){
        x = nx;
        y = ny;
    }
}
```
현재 사각형의 위치를 이동하는 함수<br>
해당 위치에 사각형을 움직일 수 있는지 판단하는 함수를 구현하여 사용함
##### 방향 계산
```java
final int[] dx = {-1, 0, 1, 0};
final int[] dy = {0, -1, 0, 1};
```
```java
int getDirection(char cmd){
    if(cmd == 'U') return U;
    if(cmd == 'L') return L;
    if(cmd == 'R') return R;
    else return D;
}
```
* 각 방향에 맞는 인덱스를 상수로 선언하여 사용함

##### 이동 가능 판단
```java
boolean isMovable(int x, int y){
    return isIn(x, y) && !isHudle(x, y);
}
```
```java
boolean isIn(int x, int y){
    return x >= 0 && x < N && y >= 0 && y < N;
}
```
```java
boolean isHudle(int x, int y){
    return map[x][y] != '.';
}
```
장애물인지 판단하는 함수와, 맵을 벗어나는지 확인하는 함수 2개를 추가로 구현하여 사용함

#### 점프
```java
void jump(){
    boolean[][] visited = new boolean[N][N];

    Queue<int[]> q = new ArrayDeque<>();
    q.add(new int[]{x, y, 0});
    visited[x][y] = true;

    while(!q.isEmpty()){
        int[] cur = q.poll();

        int X = cur[0];
        int Y = cur[1];
        int cnt = cur[2];

        if(getDistance(X, Y) > m) continue;
        if(isHudle(X, Y)) map[X][Y] = ink[inkIndex];

        for(int d = 0; d < 4; d++){
            int nx = X + dx[d];
            int ny = Y + dy[d];

            if(!isIn(nx, ny) || visited[nx][ny]) continue;
            visited[nx][ny] = true;

            q.add(new int[]{nx, ny, cnt+1});
        }
    }

    inkIndex = (inkIndex+1) % I;
    m = 0;
}
```
BFS를 사용하여 $m$ 범위 이내의 블럭 중 장애물에 잉크를 묻힘

##### 거리 계산
```java
int getDistance(int nx, int ny){
    return Math.abs(x - nx) + Math.abs(y - ny);
}
```