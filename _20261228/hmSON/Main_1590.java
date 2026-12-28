package silver_4;

import java.io.*;
import java.util.*;

public class Main_1590 {

    /*
     * 자료구조 및 알고리즘 : 수학, 이분 탐색, 브루트 포스 중 택일
     *
     * 각 버스는 초기 운행 시각, 배차 간격, 대수 정보를 가짐
     * 버스 터미널 도착 시점을 기준으로 몇 분을 더 기다려야 버스에 탑승할 수 있는가?
     *
     * 어떤 버스든 일단, 도착 시점 이후로 배차되기만 하면 탑승할 수 있음
     * 버스 종류 최대 50, 각 버스별 배차 대수 최대 100이므로 사실 브루트 포스를 해도 최대 50 * 100번의 연산일 뿐이지만,
     * 버스 배차 순서에 대해 이분 탐색을 적용하면 50 * 8번의 연산으로도 몇번째 버스를 타야 하는지 충분히 구할 수 있고,
     * 애초에 최소 대기 시간을 직접 구할 수 있지 않나?
     */

    // 문제 조건상 대기 시간이 1,000,000을 넘길 수 없음
    static final int INF = 1_000_001;
    static int curTime;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        curTime = Integer.parseInt(st.nextToken());

        int minWaitTime = INF;
        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int interval = Integer.parseInt(st.nextToken());
            int cnt = Integer.parseInt(st.nextToken());

            int waitTime = getWaitingTime(start, interval, cnt);
            if(waitTime == -1) continue;
            minWaitTime = Math.min(minWaitTime, waitTime);
        }

        System.out.println(minWaitTime == INF ? -1 : minWaitTime);
    }

    // 현재 시각을 기준으로 버스에 탑승 가능한 가장 짧은 대기 시간 반환
    // 탑승할 수 없으면 -1 반환
    static int getWaitingTime(int start, int interval, int cnt) {
        int busIdx = curTime <= start ? 0 : (curTime - start + interval - 1) / interval;
        if(busIdx > cnt - 1) return -1;
        return start + interval * busIdx - curTime;
    }

}

/*
해당 문제를 이분 탐색으로 풀 경우
(31 ~ 40) 라인을 아래와 같이 수정하고

    for(int i=0; i<n; i++) {
        st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int interval = Integer.parseInt(st.nextToken());
        int cnt = Integer.parseInt(st.nextToken());

        int boardingTime = getBoardingTime(start, interval, cnt - 1);
        if(boardingTime == -1) continue;

        minWaitTime = Math.min(minWaitTime, boardingTime - curTime);
    }

이분 탐색을 담당할 메서드를 추가하는 것으로 해결할 수 있음

    static int getBoardingTime(int start, int interval, int hi) {
        int lo = 0, res = -1;

        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int boardingTime = start + (interval * mid);
            if(boardingTime >= curTime) {
                res = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return res == -1 ? -1 : start + (interval * res);
    }
 */
