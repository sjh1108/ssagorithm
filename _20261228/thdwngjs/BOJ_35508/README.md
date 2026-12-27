# [BOJ] 35508_Good Bye, 토마토! / 골드 4 / 송주헌

## 문제 풀이
심사 위원 두 명에게서 받는 최고점의 합이 최대값이 되도록 하는 요리를 만드는 방법

## 해결 과정
1. 시간 순으로 요리를 정렬함
2. 투 포인터를 활용하여 1회 탐색으로 완탐 수행

## 코드
### 입력 및 정렬
```java
// Time A B
List<long[]> list = new ArrayList<>();

long max = 0;
for(int i = 0; i < N; i++){
    StringTokenizer st = new StringTokenizer(br.readLine());

    long T = Long.parseLong(st.nextToken());
    long A = Long.parseLong(st.nextToken());
    long B = Long.parseLong(st.nextToken());

    list.add(new long[]{T, A, B});
    // 입력 과정에서 1개 단위 최댓값을 갱신함
    // 문제에서 조건으로 T <= D 주어짐
    max = Math.max(max, A+B);
}

Collections.sort(list, Comparator.comparing(o -> o[0]));
```

### 투 포인터
```java
for(int r = N-1; r >= 0; r--){
    while(l < N && list.get(l)[0] + list.get(r)[0] <= D){
        maxA = Math.max(maxA, list.get(l)[1]);
        maxB = Math.max(maxB, list.get(l)[2]);
        l++;
    }

    if(l > 0){
        max = Math.max(max, maxA + list.get(r)[2]);
        max = Math.max(max, list.get(r)[1] + maxB);
    }
}
```
오른쪽 포인터 반복문에서<br>
왼쪽 포인터를 옮겨가며 A와 B의 최대값을 갱신함

이때 왼쪽 포인터의 객체와 오른쪽 포인터의 요리 소요 시간 합이 D를 초과하지 않는 경우만 탐색함

이때 왼쪽 포인터가 한번도 움직이지 않은 경우는 갱신하지 않음

#### 갱신
```java
if(l > 0){
    max = Math.max(max, maxA + list.get(r)[2]);
    max = Math.max(max, list.get(r)[1] + maxB);
}
```
여기서 오른쪽 포인터의 B값 혹은 A값을 활용하는 모습