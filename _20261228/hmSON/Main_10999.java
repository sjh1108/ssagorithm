package Rank7.platinum_4;

import java.io.*;
import java.util.*;

public class Main_10999 {

    /*
     * 자료구조 및 알고리즘 : 지연 갱신 세그먼트 트리
     *
     * 지속적인 갱신이 발생하는 구간합 문제 -> 세그먼트 트리
     * 그러나 단일 갱신이 아닌 구간 갱신이 주어짐 -> 기존 갱신 로직으로 처리할 수 없음
     * 구간 갱신 쿼리를 처리하기 위해 지연 갱신이 필요함
     * 각 노드별로 현재 자신의 아래에 있는 모든 구간에 어떤 값을 더해야 하는지 기록할 수단을 가져야 함
     *
     * 기존 세그먼트 트리 문제를 풀 때 사용했던 Bottom-Up 로직 대신 Top-Down 로직을 적용
     * 지연 갱신 과정의 적용 편의를 위함
     */

    static int n, p = 1;
    static long[] tree, lazy;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken());

        long[] arr = new long[n];
        for(int i=0; i<n; i++) {
            arr[i] = Long.parseLong(br.readLine());
        }

        build(arr);

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<q; i++) {
            st = new StringTokenizer(br.readLine());
            char cmd = st.nextToken().charAt(0);
            int left = Integer.parseInt(st.nextToken()) - 1;
            int right = Integer.parseInt(st.nextToken()) - 1;

            if(cmd == '1') {
                long val = Long.parseLong(st.nextToken());
                update(1, 0, p-1, left, right, val);
            } else {
                sb.append(query(1, 0, p-1, left, right)).append("\n");
            }
        }

        System.out.print(sb);
    }

    // 세그먼트 트리 초기화
    // 빌드 로직은 Bottom-Up 방식을 사용해도 문제 없음
    static void build(long[] arr) {
        while(p < n) p <<= 1;
        tree = new long[p*2];
        lazy = new long[p*2];

        for(int i=0; i<n; i++) tree[p+i] = arr[i];
        for(int i=p-1; i>0; i--) tree[i] = tree[i << 1] + tree[i << 1 | 1];
    }

    // 지연 갱신 값을 세그먼트 트리에 적용
    // 현재 다루는 구간에 대해 lazy[x]에 메모된 값에 구간 크기를 곱해 tree[x]에 더한다
    // 노드 x가 리프 노드가 아니라면 두 하위 노드에 lazy[x] 값을 그대로 전파시킨다
    // lazy[x]는 실제 트리에 적용되었으므로 다시 0으로 초기화한다
    static void push(int x, int left, int right) {
        if(lazy[x] == 0) return;

        tree[x] += lazy[x] * (right - left + 1);
        if(left != right) {
            lazy[x << 1] += lazy[x];
            lazy[x << 1 | 1] += lazy[x];
        }
        lazy[x] = 0;
    }

    // 구간 갱신 메서드
    // 루트부터 내려가면서 현재 다루는 구간이 쿼리 범위 내에 완전히 들어가면 해당 위치에 더해야 할 값을 lazy[x]에 메모
    // 각 구간에 도달할 때마다 lazy[x]에 기록되었던 기존 값을 세그먼트 트리에 적용해야 함
    static void update(int x, int left, int right, int ql, int qr, long val) {
        push(x, left, right);
        if(left > qr || right < ql) return;

        if(left >= ql && right <= qr) {
            lazy[x] += val;
            push(x, left, right);
            return;
        }

        int mid = left + (right - left) / 2;
        update(x << 1, left, mid, ql, qr, val);
        update(x << 1 | 1, mid+1, right, ql, qr, val);

        tree[x] = tree[x << 1] + tree[x << 1 | 1];
    }

    // 구간 질의 처리 메서드
    // 루트부터 내려가면서 현재 다루는 구간이 쿼리 범위 내에 완전히 들어가면 해당 위치의 값을 반환
    // 갱신 로직과 동일하게 각 구간에 도달할 때마다 lazy[x]에 기록된 값을 세그먼트 트리에 적용해야 함
    static long query(int x, int left, int right, int ql, int qr) {
        push(x, left, right);
        if(left > qr || right < ql) return 0;
        if(left >= ql && right <= qr) return tree[x];

        int mid = left + (right - left) / 2;
        return query(x << 1, left, mid, ql, qr) + query(x << 1 | 1, mid+1, right, ql, qr);
    }

}