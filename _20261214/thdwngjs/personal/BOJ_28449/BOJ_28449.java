import java.io.*;
import java.util.*;

/*
 * [BOJ] 28449_누가 이길까 / 골드 5 / 송주헌
 * HI 팀 N명과 ARC팀 M명의 점수를 1:1 매칭하여 점수 비교를 했을 때 승자 수 계산
 * 1 <= N, M <= 100,000 / 1 <= 각 팀원의 점수 <= 100,000
 * 
 * 풀이 과정
 * 1. HI팀과 ARC팀의 팀원을 점수 순으로 정렬
 * 
 * 2. HI팀 인원을 반복문으로 순회하면서
 *  HI 팀원 HI_a에 대하여 이분 탐색을 통해서 무승부 시작 지점과 끝나는 지점을 연산
 * 
 * 3. 연산된 무승부 구간의 전후를 통해 승패 구간을 누적하여 정답 도출
 * 
 */

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] hi = new int[N];
        int[] arc = new int[M];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            hi[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(hi);
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < M; i++){
            arc[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arc);

        long WINH = 0L;
        long WINA = 0L;
        long DRAW = 0L;
        for(int i = 0; i < N; i++){
            int h = hi[i];

            int drawStart = M;
            int drawEnd = -1;

            int left = 0;
            int right = M-1;
            while(left <= right){
                int mid = (left + right) / 2;

                if(arc[mid] >= h){
                    drawStart = mid;
                    right = mid-1;
                } else{
                    left = mid+1;
                }
            }

            left = Math.max(0, drawStart-1);
            right = M-1;
            while(left <= right){
                int mid = (left + right) / 2;
                
                if(arc[mid] <= h){
                    drawEnd = mid;
                    left = mid + 1;
                } else{
                    right = mid - 1;
                }
            }

            WINH += drawStart;
            WINA += M - drawEnd - 1;
            DRAW += drawEnd - drawStart + 1;
        }

        System.out.println(WINH + " " + WINA + " " + DRAW);
    }
}