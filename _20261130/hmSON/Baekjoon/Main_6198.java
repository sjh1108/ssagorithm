package gold_5;

import java.io.*;
import java.util.*;

public class Main_6198 {

    /*
     * 자료구조 및 알고리즘 : 스택, 단조 스택
     *
     * 각 빌딩이 볼 수 있는 옥상의 수는, 오른쪽으로 처음 만나는 자신 이상 높이의 빌딩 직전까지의 빌딩 수와 같음
     * 따라서 빌딩마다 오른쪽에서 처음으로 자신보다 크거나 같은 빌딩의 위치만 알면 됨
     *
     * 높이가 순감소하는 인덱스 스택을 유지하면서, 현재 빌딩이 스택 top 이상 높이라면
     * 그 빌딩의 시야를 막는 첫 빌딩이 현재 빌딩이므로 사이의 빌딩 수를 더하고 꺼냄
     * 끝까지 남은 빌딩은 막는 빌딩이 없으므로 마지막 빌딩까지 모두 볼 수 있음
     *
     * 각 빌딩은 스택에 한 번 들어가고 한 번 나오므로 O(N)
     */

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] height = new int[n];
        for(int i=0; i<n; i++) {
            height[i] = Integer.parseInt(br.readLine());
        }

        int top = 0;
        long cnt = 0; // 최대 N(N-1)/2 이므로 int 범위를 넘을 수 있음
        int[] stack = new int[n]; // 높이가 순감소하도록 유지되는 빌딩 인덱스
        for(int i=0; i<n; i++) {
            // 같은 높이도 시야를 막으므로 <= 일 때 꺼냄
            while(top > 0 && height[stack[top-1]] <= height[i]) {
                cnt += i - stack[top-1] -1; // 꺼내는 빌딩과 현재 빌딩 사이의 빌딩 수
                top--;
            }

            stack[top++] = i;
        }

        // 남은 빌딩은 오른쪽 끝까지 막히지 않음
        while(top > 0) {
            cnt += n - stack[top-1] - 1;
            top--;
        }

        System.out.println(cnt);
    }

}