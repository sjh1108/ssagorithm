import java.io.*;
import java.util.*;

public class Main {

    /*
     * 자료구조 및 알고리즘 : 이진 탐색 트리, 분할 정복, 이분 탐색, 스택
     *
     * BST의 전위 순회 결과로 후위 순회 결과를 구해야 함
     * 구간 [l, r]에서 preOrder[l]이 루트, 나머지는 루트보다 작은 값이 앞 / 큰 값이 뒤에 몰려 있음
     * -> 경계(오른쪽 서브트리의 루트)를 이분 탐색으로 찾아 좌우 구간으로 분할
     *
     * 경사 트리면 깊이가 최대 10만이라 재귀 대신 명시적 스택 사용
     * -> 첫 방문 시 오른쪽, 왼쪽 순으로 넣어 왼쪽부터 처리
     * -> 두 번째 방문(자식 처리 완료) 시 루트 출력
     */

    static int[] preOrder;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        preOrder = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++) {
            preOrder[i] = Integer.parseInt(st.nextToken());
        }

        StringBuilder sb = new StringBuilder();
        boolean[] visited = new boolean[n]; // 구간 시작(루트) 기준 첫 방문 여부
        int[][] stack = new int[n][2];      // {구간 시작, 구간 끝}
        int top = 1;
        stack[top-1][0] = 0;
        stack[top-1][1] = n-1;

        while(top > 0) {
            int[] cur = stack[top-1];

            // 두 번째 방문이거나 리프면 루트 출력
            if(visited[cur[0]] || cur[0] == cur[1]) {
                sb.append(preOrder[cur[0]]).append(" ");
                top--;
                continue;
            }

            visited[cur[0]] = true;
            int rightRoot = searchRightNode(cur[0] + 1, cur[1], preOrder[cur[0]]);

            // 오른쪽 서브트리 먼저 넣어서 나중에 처리
            if(rightRoot != -1) {
                stack[top][0] = rightRoot;
                stack[top][1] = cur[1];
                top++;
            }

            // 루트 바로 다음 값이 더 작으면 왼쪽 서브트리 존재
            if(preOrder[cur[0] + 1] < preOrder[cur[0]]) {
                stack[top][0] = cur[0] + 1;
                stack[top][1] = rightRoot == -1 ? cur[1] : rightRoot - 1;
                top++;
            }
        }

        System.out.println(sb);
    }

    // [lo, hi]에서 현재 다루는 서브트리의 루트 값보다 큰 첫 위치 (오른쪽 서브트리의 루트), 없으면 -1
    static int searchRightNode(int lo, int hi, int val) {
        int ans = -1;

        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if(preOrder[mid] > val) {
                ans = mid;
                hi = mid - 1;
            }
            else  lo = mid + 1;
        }

        return ans;
    }

}