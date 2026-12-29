# [BOJ] 17393_다이나믹 롤러 / 실버 3 / 송주헌

## 문제 풀이
이미 문제에서 오름차순이라고 주어졌기 때문에<br>
현재 탐색하는 인덱스보다 더 큰 지점을 찾으면 될 것<br>
하지만 $N$의 범위가 $1 ≤ N ≤ 5 × 10^5$ 이기 때문에<br>
완탐으로는 시간이 빡빡하다<br>
따라서 이분탐색을 활용해야 하는 문제로 이해할 수 있다.<br>

## 범위 내 탐색
```java
for(int i = 0; i < N; i++){
    int res = binarySearch(B, A[i]);
    print(res - i - 1);
}
```

## 이분탐색
```java
int binarySearch(long[] arr, long target){
    int left = 0;
    int right = N;

    while(left < right){
        int mid = left + ((right - left) / 2);

        if(arr[mid] <= target){
            left = mid + 1;
        } else{
            right = mid;
        }
    }

    return left;
}
```
기초적인 이분탐색 코드, 현재 target보다 더 큰 범위를 찾는 코드다.