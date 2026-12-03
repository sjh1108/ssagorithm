# [BOJ] 14588_Line Friends(Small)

## 입력
N(1 < N <= 300)개의 선분, Q(1 <= Q <= 300)의 쿼리가 주어짐 <br>
선분은 L_i 와 R_i로 주어짐 (-1,000,000 <= L_i <= R_i <= 1,000,000)<br>

해당 쿼리에서 선분 2개가 주어지고, 그 선분이 인접한 거리가 몇인지 출력<br>
   * 선분 인접 : 해당 선분이 맞닿아 있음<br>
   * 선분 인접 거리 : 인접한 선분을 몇 번 거쳐야하는지<br>

## 풀이
N이 300이기 때문에 플로이드 워셜로 접근함 ($300^3$ == 27,000,000)<br>
선분 인접 판명을 완탐으로 판별($O(N^2)$) 이후, 인접 거리 계산($O(N^3)$)<br>
**-> $O(N^3)$의 시간 복잡도**

### 구현
1. 선분 인접 판명
```java
for(int i = 1; i <= N; i++){
    for(int j = i + 1; j <= N; j++){
        if(isFriendly(i, j)){
            friendMap[i][j] = friendMap[j][i] = 1;
        }
    }
}
```
각 선분이 인접하는지 완전 탐색을 통하여 판별

2. 인접 거리 연산
```java
for(int k = 1; k <= N; k++){
    for(int i = 1; i <= N; i++){
        for(int j = 1; j <= N; j++){
            friendMap[i][j] = friendMap[j][i]
                            = Math.min(
                                friendMap[i][j], 
                                friendMap[i][k] + friendMap[k][j]
                            );
        }
    }
}
```
플로이드-워셜 알고리즘을 활용하여 각 선분의 인접 거리를 연산함

3. 선분 인접 판명
```java
boolean isFriendly(int i, int j){
    int li = line[i][0], ri = line[i][1];
    int lj = line[j][0], rj = line[j][1];

    if(li > rj || ri < lj) return false;

    return true;
}
```
각 선분이 벗어나는 경우라면 $false$, 아니라면 인접하는 경우기에 $true$ 반환

 
## 구현 노트
처음에 인접 판별을 케이스 별로 나누어서 구현했음
```java
boolean isFriendly(int i, int j){
    // case 1
    // --
    //  --
    if(li <= lj){
        if(lj <= ri){
            return true;
        }
    }

    // case 2
    //  --
    // --
    if(li >= lj){
        if(li <= rj){
            return true;
        }
    }

    // case 3
    // ---
    //  -
    if(li <= lj){
        if(rj <= ri){
            return true;
        }
    }
    
    // case 4
    //  -
    // ---
    if(lj <= li){
        if(ri <= rj){
            return true;
        }
    }

    return false;
}
```
근데 제출 이후, 다른 사람 풀이를 확인해 보았더니,<br>
 인접하지 않는 것을 판별하는 케이스가 더 적었음<br>
그래서 해당 코드 참고하여 재작성함