# [BOJ] 1091_카드 섞기 / 골드 5 / 송주헌
이 풀이는 틀린 풀이입니다.
사유 : 검증하지 않고 풀었으나, 정답이 된 경우

## 풀이
카드를 섞고, 검증하는 과정을 반복하면 됨
검증 도중에 초기 배열의 형태로 되돌아 온다면 중단

```java
while(!isMatched()){
    if(cnt > 0 && Arrays.equals(card, original)){
        System.out.println(-1);
        return;
    }

    shuffle();
    cnt++;
}
```

### shuffle
```java
void shuffle(){
    int[] next = new int[N];

    for(int i = 0; i < N; i++){
        next[S[i]] = card[i];
    }

    card = next;
}
```
단순 구현

### match
```java
boolean isMatched(){
    for(int i = 0; i < N; i++){
        if(P[card[i]] != (i % 3)) return false;
    }

    return true;
}
```
단순 구현<br>
각 카드가 원하는대로 매칭 되는지 확인하면 됨