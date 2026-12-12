import java.io.*;
import java.util.*;

/*
 * [BOJ] 28449_누가 이길까 / 골드 5 / 송주헌
 * HI 팀 N명과 ARC팀 M명의 점수를 1:1 매칭하여 점수 비교를 했을 때 승자 수 계산
 * 1 <= N, M <= 100,000 / 1 <= 각 팀원의 점수 <= 100,000
 * 
 * 풀이 과정 ( 상위 풀이 보고 해결, 누적합 풀이 )
 * 1. HI의 점수를 누적시켜가며 연산하는 배열 선언
 * 
 * 2. ARC의 점수를 통해 승, 패, 무승부 횟수 연산
 * 
 */

class Main {
    private static final int MAX_SIZE = 100_001;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        int[] preSum = new int[MAX_SIZE];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            preSum[Integer.parseInt(st.nextToken())]++;
        }
        for(int i = 1; i < MAX_SIZE; i++){
            preSum[i] += preSum[i-1];
        }

        long win, lose = 0L, draw = 0L;
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < M; i++){
            int arc = Integer.parseInt(st.nextToken());

            lose += preSum[arc - 1];
            draw += preSum[arc] - preSum[arc - 1];
        }

        win = (long)N * M - lose - draw;
        System.out.println(win + " " + lose + " " + draw);
    }
}