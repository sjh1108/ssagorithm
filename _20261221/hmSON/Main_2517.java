package Rank6.platinum_4;

import java.io.*;
import java.util.*;

public class Main_2517 {

    /*
     * 자료구조 및 알고리즘 : 값 압축, 세그먼트 트리
     *
     * 해당 문제에 대해 통과할 것으로 예상되는 구상은 총 2가지
     * 1. 입력받은 평소 실력값에 대한 구간 최소값 세그트리와 이미 처리된 값의 카운트에 대한 구간합 세그트리를 이용하여 아직 조회하지 않은 앞 사람 수 구하기
     * 2. 평소 실력값을 압축하여 0~N-1로 매칭하고 이미 처리된 값의 카운트에 대한 구간합 세그트리를 이용하여 실력이 더 높은 앞 사람 수 구하기
     *
     * 현재 풀이는 2번 안을 적용한 풀이임
     * - 실력값 배열을 복제/ 정렬한 뒤 0 ~ N-1과 매칭시켜 값을 압축
     * - 압축 결과를 기존 배열 대신 사용
     * - 구간합 세그트리는 현재 자신보다 앞에 있는 모든 사람의 수이며, 각 인덱스는 0 ~ N-1로 압축된 실력값임
     * - 따라서 역전 불가능한(자신보다 앞에 있으면서 실력값도 높은) 사람의 수는 실력값 x ~ N-1 구간의 사람 수임
     */

    static int n, p = 1;
    static int[] tree;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        int[] values = new int[n];
        for(int i=0; i<n; i++) {
            values[i] = Integer.parseInt(br.readLine());
        }

        // 값 압축 단계
        int[] sorted = values.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> rank = new HashMap<>();
        int idx = 0;
        for(int v : sorted) {
            // 해당 문제는 모든 사람의 실력값이 다름을 전제로 함
            // 배열 내 중복값에 의한 순위 변질을 방지하려면 containsKey로 한 번 걸러내야 함
            rank.put(v, idx++);
        }

        for(int i=0; i<n; i++) {
            values[i] = rank.get(values[i]);
        }

        // 세그트리 설계 및 순위 계산
        while(p < n) p <<= 1;
        tree = new int[p*2];

        StringBuilder sb = new StringBuilder();
        for(int v : values) {
            sb.append(getCnt(v) + 1).append("\n");
            update(v);
        }

        System.out.print(sb);
    }

    // 구간합 반환 - 자신보다 앞에 있으면서 실력값이 높은 사람 수
    static int getCnt(int left) {
        left += p;
        int right = n - 1 + p;

        int cnt = 0;
        while(left <= right) {
            if(left % 2 == 1) cnt += tree[left++];
            if(right % 2 == 0) cnt += tree[right--];
            left >>= 1;
            right >>= 1;
        }

        return cnt;
    }

    // 구간합 갱신
    static void update(int idx) {
        idx += p;
        tree[idx] = 1;

        while(idx > 1) {
            idx >>= 1;
            tree[idx] = tree[idx << 1] + tree[idx << 1 | 1];
        }
    }

}