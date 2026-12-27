# [BOJ] 19592_장난감 경주 / 실버 5 / 송주헌

## 문제 해석
1. 모든 경주자는 일정한 속도로 움직임
2. 하지만 반칙쟁이 나는 부스터를 써서 잠깐동안 더 빠르게 움직일 수 있음
3. 근데 반칙이니까 안걸리려면 부스터를 최소한으로 써야하는데
4. 이 최소 사용 시간이 몇초인가?

## 문제 풀이
1. 전체 참가자 중에 1등의 도착 시간을 연산함
2. 부스터를 사용하지 않고도 1등을 하는 경우에는 종료
3. 아닌 경우
    1. 부스터를 최대로 사용해도 1등을 하지 못하는 경우 종료
    2. 부스터를 사용하지 않는 시간과 최대 시간에서 이분 탐색을 통해 연산

## 코드

### 입력 및 초기 1등 시간 연산
```java
for(int i = 0; i < N; i++){
    V[i] = Integer.parseInt(st.nextToken());

    if(i < N-1){
        double time = (double)X / V[i];
        if(time < minOrderTime){
            minOrderTime = time;
        }
    }
}
```

### 부스터를 사용하지 않는 시간 연산
```java
int mySpeed = V[N-1];
double noBoosterTime = (double) X / mySpeed;

// 부스터를 사용하지 않고 1등을 하는 경우 종료
if(noBoosterTime < minOrderTime){
    sb.append(0);
    sb.append('\n');
    continue;
}
```

### 부스터를 최대로 사용한 시간 연산
```java
double maxBoosterTime = 1.0 + (double)(X - Y) / mySpeed;
// 부스터를 최대로 사용해도 1등을 하지 못하는 경우 종료
if(maxBoosterTime >= minOrderTime){
    sb.append(-1);
    sb.append('\n');
    continue;
}
```

### 이분 탐색
```java
int lo = 1;
int hi = Y;
while(lo < hi){
    int mid = lo + (hi - lo) / 2;
    double time = 1.0 + (double)(X - mid) / mySpeed;

    if(time < minOrderTime){
        hi = mid;
    } else{
        lo = mid + 1;
    }
}
```
부스터 사용 시간을 이분 탐색을 통해 연산