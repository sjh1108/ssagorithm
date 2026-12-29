package silver_5;

import java.io.*;
import java.util.*;

public class Main_19592 {

    /*
     * 자료구조 및 알고리즘 : 수학, 이분 탐색, 브루트포스 중 택일
     *
     * 경주에서 반드시 단독 우승하기 위해 참가자 N이 1초간 부스터를 사용해 이동해야 하는 최소 거리는 얼마인가?
     * 만약 부스터 없이도 단독 우승이 가능하면 0을, 단독 우승이 불가능하면 -1을 출력한다.
     * 부스터 속도 한계치 Y가 존재하므로 이 이상의 속도를 낼 수는 없으며 부스터 사용 시간도 1초로 고정된다.
     *
     * 다른 참가자는 중요하지 않고 오직 자신을 제외한 가장 빠른 참가자가 몇 초만에 도착하는 지만 확인하면 된다.
     * 자신을 제외한 가장 빠른 참가자가 t초만에 도착했을 때,
     * 자신은 (t-1)초간 움직이는 거리를 뺀 나머지 거리를 부스터를 이용해 통과할 수 있는지만 판단하면 된다.
     * 각 참가자의 도착 시간이 정수로 떨어지지 않을 수 있다.
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        while(tc-- > 0) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            double totalDist = Double.parseDouble(st.nextToken());
            int speedLimit = Integer.parseInt(st.nextToken());

            double minTime = totalDist;
            st = new StringTokenizer(br.readLine());
            for(int i=0; i<n-1; i++) {
                int mps = Integer.parseInt(st.nextToken());
                minTime = Math.min(minTime, totalDist/mps);
            }

            int myMps = Integer.parseInt(st.nextToken());
            sb.append(getRequiredSpeed(minTime, totalDist, myMps, speedLimit)).append("\n");
        }

        System.out.print(sb);
    }

    static int getRequiredSpeed(double minTime, double totalDist, int myMps, int speedLimit) {
        if(totalDist / myMps < minTime) return 0;
        if(minTime < 1) return minTime * speedLimit > totalDist ? (int)totalDist : -1;

        int remainingDist = (int)(totalDist - ((minTime - 1) * myMps) + 1);
        return speedLimit >= remainingDist ? remainingDist : -1;
    }

}