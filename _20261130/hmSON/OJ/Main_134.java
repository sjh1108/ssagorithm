import java.io.*;
import java.util.*;

public class Main_134 {

    /*
     * 자료구조 및 알고리즘 : 분할 정복, 재귀
     *
     * 포화 이진 트리의 중위 순회 결과로 깊이별 노드를 복원해야 함
     * 포화 이진 트리에서는 구간의 정중앙이 항상 그 부분 트리의 루트
     * -> 중앙을 현재 깊이에 기록하고, 좌우 구간을 깊이 +1로 재귀
     * -> 왼쪽 구간을 먼저 방문하므로 각 깊이에는 왼쪽부터 순서대로 쌓임
     */

    static StringBuilder[] sb; // sb[d] = 깊이 d+1의 이름표들
    static int[] tree;         // 중위 순회 순서의 이름표

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int level = Integer.parseInt(br.readLine());
        int len = (1<<level) - 1;

        tree = new int[len];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0; i<len; i++) {
            tree[i] = Integer.parseInt(st.nextToken());
        }

        sb = new StringBuilder[level];
        for(int i=0; i<level; i++) {
            sb[i] = new StringBuilder();
        }

        recur(0, len-1, 0);

        for(int i=0; i<level; i++) {
            System.out.println(sb[i]);
        }
    }

    // [left, right] 구간의 부분 트리를 depth 깊이부터 기록
    static void recur(int left, int right, int depth) {
        if(left > right) return;

        int mid = left + (right - left) / 2; // 서브 트리의 루트
        sb[depth].append(tree[mid]).append(" ");

        recur(left, mid-1, depth+1);
        recur(mid+1, right, depth+1);
    }

}