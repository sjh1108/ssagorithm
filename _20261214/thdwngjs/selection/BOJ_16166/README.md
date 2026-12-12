# [BOJ] 16166_서울의 지하철 / 골드 4 / 송주헌
## 문제
N개의 지하철 호선이 있고, 최소한의 환승을 거쳐 목적지에 가는 환승 횟수를 구하는 문제

### 입력
첫째 줄에 서울의 지하철 호선의 개수 $N(1 ≤ N ≤ 10)$이 주어진다.<br>
둘째 줄부터 순서대로 각 호선이 지나가는 역에 대한 정보가 주어진다.<br>
각 호선은 $K(1 ≤ K ≤ 10)$개의 역을 지나며<br>
$a_{NK} (0 \le a_{NK} \le 2^{32} - 1)$의 역을 지나감<br>
마지막 줄에는 도착 역의 번호가 주어짐

각 지하철에는 순환선이 존재할 수 있음

### 출력
최소 환승 횟수, 도달 할 수 없을 경우엔 $-1$ 출력

## 관찰
1. 역의 번호가 너무 큰 숫자임, 배열로 관리하기엔 버거움 &rarr; 해쉬맵 사용
2. 최대 환승 횟수는 9회, 최대 10호선으로 관리되기 때문
3. 출발지 혹은 도착지를 경유하는 노선이 없는 경우엔 절대 도달할 수 없음
4. 출발역과 목적역이 동일한 경우는 최소 환승 횟수는 0임
5. 출발지에서 시작하는 노선을 출발지와 노선의 정보를 큐에 담고, 환승과 다음 역으로 이동하는 경우를 BFS로 탐색하면 정답을 도출할 수 있을 것으로 예상됨

## 풀이
### 자료구조
1. 역 번호 $HashMap$
```java
Map<Integer, Integer> stationCounter = new HashMap<>();
```
역 번호가 실질 활용 범위에 비해서 너무 큼, 최대 $N * K$개 등장할 수 있으나 범위는 $2^{33}$에 가까움<br>
따라서 등장한 순으로 id값을 부여하여 관리함

2. 노선 - 역 $List$
```java
List<List<Integer>> lineStation = new ArrayList<>();
```
해당 노선이 경유하는 역을 $List$형태로 관리

3. 역 - 노선 $List$
```java
List<List<Integer>> stationLine = new ArrayList<>();
```
해당 역을 경유하는 노선을 $List$형태로 관리

4. 거리 배열
```java
int[][] dist = new int[total][N];
```
전체 역에 대한 최소 환승 횟수를 관리하는 배열

### 코드 해설
#### 1. 입력
```java
for(int line = 0; line < N; line++) {
    int K = input();
    for(int i = 0; i < K; i++) {
        int station = input();

        // 처음 등장한 역인 경우 id값 부여
        if(!stationCounter.containsKey(station)) {
            stationCounter.put(station, counter++);
            stationLine.add(new ArrayList<>());
        }

        // HashMap으로 관리되는 id값을 통해 lineStation과 stationLine 업데이트
        int id = stationCounter.get(station);
        lineStation.get(line).add(id);
        stationLine.get(id).add(line);
    }
}
```

#### 2. 출발지 혹은 목적지가 노선에 포함되지 않는 경우
```java
if( // 출발지가 역을 관리하는 자료 구조에 없는 경우
    !stationCounter.containsKey(0)
    // 목적지가 없는 경우
    || !stationCounter.containsKey(target)){
    System.out.println(-1);
    return;
}
```
두 경우 중 하나라도 만족하는 경우엔 도달할 수 없음
#### 3. 출발역과 목적역이 같은 경우
```java
if(startId == targetId) {
    System.out.println(0);
    return;
}
```
이 경우에는 탐색이 불필요함

#### 4. 거리 배열 초기화 및 $Queue$ 초기화
```java
final int OVER_TRANSFER;
```
최대 환승 횟수는 10 이상일 수 없음

```java
// 전체 역의 개수
int total = counter;
int[][] dist = new int[total][N];
for(int[] arr: dist) {
    Arrays.fill(arr, OVER_TRANSFER);
}
```
해당 역에 대한 최소 환승 횟수 초기화
*  복기 중 안 사실<br>
    &rarr; 노선별 최소 환승횟수가 아닌 해당 역에 대한 최소 환승횟수를 연산하는 것이기에<br>
    1차원 배열로 사용해도 될 것 같음

```java
Queue<int[]> q = new ArrayDeque<>();
for(int startLine : stationLine.get(startId)){
    dist[startId][startLine] = 0;
    q.add(new int[]{startId, startLine, 0});
}
```
출발역을 경유하는 노선을 순회하며 해당 노선과 출발역에 대한 정보를 $Queue$에 삽입

#### 5. BFS
```java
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
```
$Queue$를 이용한 $BFS$를 통해 정답 도출