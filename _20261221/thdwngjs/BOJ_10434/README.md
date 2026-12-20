# [BOJ] 10434_행복한 소수 / 실버 3 / 송주헌

## 풀이

### 소수가 아닌 수 찾기
```java
static final int CAP = 10001;
static boolean[] isNotPrime = new boolean[CAP];
static{
    isNotPrime[0] = isNotPrime[1] = true;

    for(int i = 2; i * i < CAP; i++){
        if(!isNotPrime[i]){
            for(int j = i*i; j < CAP; j += i){
                isNotPrime[j] = true;
            }
        }
    }
}
```

1. 문제에서 주어지는 최대값을 상수로 선언
2. 배열을 생성하여 객체가 생성되는 시점에 초기화되도록 구현하였음
3. 에라토스테네스의 체를 활용해 소수가 아닌 수 검증

### 소수가 아닌 수면 NO 맞으면 행복한 수인지 확인
```java
if(isHappyPrime(M)){
    print("YES");
}
else{
    print("NO");
}
```

#### 행복한 수인지 확인
```java
private static boolean isHappyPrime(int M){
    if(isNotPrime[M]) return false;

    Set<Integer> set = new HashSet<>();

    while(M != 1 && !set.contains(M)){
        set.add(M);
        M = getSquareSum(M);
    }
    
    return M == 1;
}
```

##### 행복한 수인지 판단하기 위한 제곱수 연산 함수
```java
private static int getSquareSum(int x){
    int sum = 0;

    while(x > 0){
        int digit = x % 10;
        sum += digit * digit;
        x /= 10;
    }

    return sum;
}
```
