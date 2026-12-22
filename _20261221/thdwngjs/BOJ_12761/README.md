# [BOJ] 12761_돌다리 / 실버 1 / 송주헌

## 풀이
이동하는 위치를 방문했는지 판단하고, 방문했다면 이동하지 않도록 구현하면 쉬울 것

```java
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
```
각 이동할 수 있는 범위에 대해서 이동 명령<br>
이동 중에 목적지에 도착할 경우엔 중단

### 이동
```java
void move(int cnt, int nxt){
    if(isOut(nxt)) return;
    if(minJump[nxt] <= cnt) return;

    q.add(new int[]{nxt, cnt});
    minJump[nxt] = cnt;
}
```
해당 위치를 이미 방문한 경우 이동하지 않음<br>
아닌 경우 해당 위치 방문 처리 후 $Queue$에 삽입

#### 이탈 검증
```java
boolean isOut(int x){
    return x < 0 || x >= MAX_SIZE;
}
```