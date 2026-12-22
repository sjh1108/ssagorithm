# [BOJ] 28456_Array Rotation / 실버 5 / 송주헌

## 풀이
Query1 과 Query2 함수를 구현하였음<br>
각 쿼리에 대한 입력을 받아 쿼리 함수 실행


### Query1
해당 라인을 한 칸 미루는 쿼리
```java
void query1(int i){
    int tmp = origin[i][N-1];
    System.arraycopy(origin[i], 0, origin[i], 1, N - 1);
    origin[i][0] = tmp;
}
```

### Query2
회전하는 쿼리
회전에 필요한 함수는 문제에 주어졌기에 구현에 대한 내용은 생략
```java
void query2(){
    copied = new int[N][N];

    for(int i = 0; i < N; i++){
        for(int j = 0; j < N; j++){
            copied[j][N - i - 1] = origin[i][j];
        }
    }

    origin = copied;
}
```
