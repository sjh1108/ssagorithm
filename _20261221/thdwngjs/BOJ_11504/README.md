# [BOJ] 11504_돌려 돌려 돌림판! / 실버 5 / 송주헌

## 풀이
$X$와 $Y$를 입력받아 돌림판을 돌려가며 $X \leq Z \leq Y$인 $Z$를 찾으면 됨

### 입력
```java
int readNumber(StringTokenizer st){
    int num = 0;

    for(int i = 0; i < M; i++){
        num *= 10;
        num += Integer.parseInt(st.nextToken());
    }

    return num;
}
```
$StringTokenizer$를 활용해 $X$와 $Y$를 입력받음

```java
int cnt = 0;
for(int i = 0; i < N; i++){
    long z = 0;
    for(int j = 0; j < M; j++){
        z *= 10;
        z += arr[(i + j) % N];
    }

    if(X <= z && z <= Y){
        cnt++;
    }
}
```
돌림판을 돌려가며 $Z$에 해당되는 값을 검증함