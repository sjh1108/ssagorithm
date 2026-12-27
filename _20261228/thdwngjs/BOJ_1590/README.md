# [BOJ] 1590_캠프가는 영식 / 실버 4 / 송주헌

## 문제 해석
영식이의 도착 시간과 버스 출발 시간이 주어짐<br>
이때 영식이가 버스를 타고 출발하기까지 최소로 기다려야 하는 시간 계산

## 입력 및 정렬
```java
List<Integer> list = new ArrayList<>();
for(int i = 0; i < N; i++){
    st = new StringTokenizer(br.readLine());

    int S = Integer.parseInt(st.nextToken());
    int I = Integer.parseInt(st.nextToken());
    int C = Integer.parseInt(st.nextToken());

    for(int j = 0; j < C; j++){
        list.add(S + (j * I));
    }
}
Collections.sort(list);
```
list에 버스 도착 시간을 모두 넣고, 시간 순 정렬

## 이분 탐색
```java
int left = 0;
int right = list.size();

int min = Integer.MAX_VALUE;
while(left < right){
    int mid = left + (right - left) / 2;

    int arrive = list.get(mid);
    if(arrive < T){
        left = mid + 1;
    } else{
        min = Math.min(min, arrive - T);
        right = mid;
    }
}
```
이분 탐색을 통해 도착 시간 이후에 출발하는 버스 시간을 찾고<br>
기다려야 하는 시간을 연산함