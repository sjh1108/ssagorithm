package gold_4;

import java.io.*;
import java.util.*;

public class Main_35508 {

    /*
     * 자료구조 : 정렬, 투 포인터(또는 이분 탐색), 누적 최대값
     *
     * 토마토 요리 N종류, 대회 총 D분간 진행, 각 요리 i에 대해 T[i]분 소요, 두 심사위원은 각각 A[i]점, B[i]점을 줄 것으로 예상
     * 최종 점수는 각 심사위원이 주는 점수의 최대값의 합. 따라서 점수에 영향을 주는 음식은 최대 2개
     * 음식의 종류는 최대 200,000이므로 최대 2개 선택이라 해도 모든 조합을 확인하는 행위는 안됨
     *
     * 시간 순으로 정렬하면 음식 하나를 선택했을 때 남는 잔여 시간이 고정되므로, 남는 잔여 시간 중 얻을 수 있는 점수 최대값을 구할 수 있음
     * 심사위원 A의 점수 배열은 유지, 심사위원 B의 점수 배열은 누적 최대값으로 다시 기록
     * 정렬 + 투 포인터를 이용해 매번 새로 탐색하는 과정을 생략할 수 있음
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int totalTime = Integer.parseInt(st.nextToken());

        int[][] food = new int[n][3]; // [ 소요 시간, 심사위원 A의 예상 점수, 심사위원 B의 예상 점수 ]
        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            food[i][0] = Integer.parseInt(st.nextToken());
            food[i][1] = Integer.parseInt(st.nextToken());
            food[i][2] = Integer.parseInt(st.nextToken());
        }

        // 소요 시간 오름차순 정렬
        Arrays.sort(food, Comparator.comparingInt(o -> o[0]));

        // 음식을 한 종류만 제출했을 때의 점수 최대값 기록
        // 동시에 심사위원 B의 예상 점수 배열을 누적 최대값으로 변경
        int maxPoint = food[0][1] + food[0][2];
        for(int i=1; i<n; i++) {
            maxPoint = Math.max(maxPoint, food[i][1] + food[i][2]);
            food[i][2] = Math.max(food[i-1][2], food[i][2]);
        }

        // 투 포인터
        // 음식 하나를 선택 -> 잔여 시간이 고정됨
        // 잔여 시간 내에 만들 수 있는 음식 중 심사위원 B의 예상 점수가 제일 높은 음식 하나 선택
        // 두 점수의 합계와 현재까지 기록된 최대 점수 비교
        int left = 0, right = n-1;
        while(left < n) {
            int remainingTime = totalTime - food[left][0];

            while(right >= 0 && food[right][0] > remainingTime) right--;
            if(right < 0) break;

            int point = food[left][1] + food[right][2];
            maxPoint = Math.max(maxPoint, point);
            left++;
        }

        System.out.println(maxPoint);
    }

    /*
    이 주석은 동일한 문제에 대해 이분 탐색을 적용한 풀이임
    시간순 정렬 + 누적 최대값 기록은 동일하게 적용(43번 라인까지)
    (49~59) 라인 대신 하단의 코드로 수정

    for(int i=0; i<n; i++) {
        int idx = lastIndexAtMost(food, totalTime - food[i][0]);
        if(idx < 0) continue;
        maxPoint = Math.max(maxPoint, food[i][1] + food[idx][2]);
    }

    그리고 이분 탐색을 담당할 static 메서드를 작성하면 결과는 동일

    static int lastIndexAtMost(int[][] food, int limit) {
        int lo = 0, hi = food.length;
        while(lo < hi) {
            int mid = (lo + hi) >>> 1;
            if(food[mid][0] <= limit) lo = mid + 1;
            else hi = mid;
        }
        return lo - 1;
    }
     */

}
