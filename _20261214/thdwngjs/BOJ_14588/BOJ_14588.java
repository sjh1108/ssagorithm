import java.io.*;
import java.util.*;

class Main {
    /*
     * [BOJ] 14588_Line Friends(Small) / 골드 5 / 송주헌
     * [입력] N(1 < N <= 300)개의 선분, Q(1 <= Q <= 300)의 쿼리가 주어짐
     *  선분은 L_i 와 R_i로 주어짐 (-1,000,000 <= L_i <= R_i <= 1,000,000)
     *  해당 쿼리에서 선분 2개가 주어지고, 그 선분이 인접한 거리가 몇인지 출력
     *  * 선분 인접 : 해당 선분이 맞닿아 있음
     *  * 선분 인접 거리 : 인접한 선분을 몇 번 거쳐야하는지
     *
     * N이 300이기 때문에 플로이드 워셜로 접근함 (300 ^ 3 == 27,000,000)
     * 선분 인접 판명을 완탐으로 판별(O(N^2)) 이후, 인접 거리 계산(O(N^3))
     * -> O(N^3)의 시간 복잡도
     * 
     * 구현 노트
     * 처음에 인접 판별을 케이스 별로 나누어서 구현했음
     * 근데 다른 사람 풀이를 확인해보니, 인접하지 않는 것을 판별하는 케이스가 더 적었음
     * 그래서 해당 코드 참고하여 재작성함
     * 이전 코드는 주석 처리 이후 제출
     */
    private static final int CAP = 10000;
    private static int[][] line;
    private static int[][] friendMap;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        line = new int[N+1][2];
        StringTokenizer st;
        for(int i = 1; i <= N; i++){
            st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

            line[i][0] = l; line[i][1] = r;
        }

        friendMap = new int[N+1][N+1];
        for(int i = 1; i <= N; i++){
            for(int j = 1; j <= N; j++){
                friendMap[i][j] = CAP;
            }
        }

        for(int i = 1; i <= N; i++){
            for(int j = i + 1; j <= N; j++){
                if(isFriendly(i, j)){
                    friendMap[i][j] = friendMap[j][i] = 1;
                }
            }
        }

        for(int k = 1; k <= N; k++){
            for(int i = 1; i <= N; i++){
                for(int j = 1; j <= N; j++){
                    friendMap[i][j] = friendMap[j][i]
                                    = Math.min(
                                        friendMap[i][j], 
                                        friendMap[i][k] + friendMap[k][j]
                                    );
                }
            }
        }

        int Q = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        while(Q-- > 0){
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if(friendMap[a][b] == CAP) friendMap[a][b] = -1;
            sb.append(friendMap[a][b]);
            sb.append('\n');
        }

        System.out.print(sb);
    }

    private static boolean isFriendly(int i, int j){
        int li = line[i][0], ri = line[i][1];
        int lj = line[j][0], rj = line[j][1];

        if(li > rj || ri < lj) return false;

        return true;
        // // case 1
        // // --
        // //  --
        // if(li <= lj){
        //     if(lj <= ri){
        //         return true;
        //     }
        // }

        // // case 2
        // //  --
        // // --
        // if(li >= lj){
        //     if(li <= rj){
        //         return true;
        //     }
        // }

        // // case 3
        // // ---
        // //  -
        // if(li <= lj){
        //     if(rj <= ri){
        //         return true;
        //     }
        // }
        
        // // case 4
        // //  -
        // // ---
        // if(lj <= li){
        //     if(ri <= rj){
        //         return true;
        //     }
        // }

        // return false;
    }
}