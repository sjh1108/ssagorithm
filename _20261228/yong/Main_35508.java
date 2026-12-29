import java.io.*;
import java.util.*;

public class Main_35508 {
    // 음식 클래스
    static class Food {
        int time;
        int a;
        int b;

        Food(int time, int a, int b) {
            this.time = time;
            this.a = a;
            this.b = b;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());
        Food[] foods = new Food[N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int time = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            foods[i] = new Food(time, a, b);
        }
        // 조리시간 기준 오름차순 정렬
        Arrays.sort(foods, (f1, f2) -> f1.time - f2.time);

        // 시간이 적게들면서 더 높은 점수를 얻을수 있는 음식을 선택하기 위함
        int[] preMaxB = new int[N];
        preMaxB[0] = foods[0].b;
        for (int i = 1; i < N; i++) {
            preMaxB[i] = Math.max(preMaxB[i - 1], foods[i].b);
        }

        int maxScore = 0;
        for (int i = 0; i < N; i++) {
            Food food = foods[i];
            maxScore = Math.max(maxScore, food.a + food.b);

            int remainTime = D - food.time;
            // 남은 시간 내 조리 가능한 인덱스
            int idx = binarySearch(foods, remainTime);

            if (idx != -1) {
                maxScore = Math.max(maxScore, food.a + preMaxB[idx]);
            }
        }
        System.out.println(maxScore);
    }

    // 이분 탐색
    static int binarySearch(Food[] foods, int remainTime) {
        int left = 0;
        int right = foods.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (foods[mid].time <= remainTime) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
}