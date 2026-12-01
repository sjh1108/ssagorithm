package silver_1;

import java.io.*;
import java.util.*;

public class Main_14426 {

    /*
     * 자료구조 및 알고리즘 : 트라이, 문자열
     *
     * 집합 S의 문자열을 트라이에 넣으면, 루트에서 시작하는 모든 경로는
     * S에 속한 어떤 문자열의 접두사가 됨
     * 따라서 검사할 문자열을 루트부터 한 글자씩 따라 내려가 끝까지 끊기지 않으면 접두사임
     *
     * 검사 한 번에 문자열 길이만큼만 탐색하므로, 모든 쌍을 비교하는 것보다 훨씬 빠름
     */

    static class Node {
        Map<Character, Node> next = new HashMap<>();
        boolean isEnd = false; // 접두사 판정에는 쓰이지 않음
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        Node root = new Node();
        Node cur;

        // 집합 S의 문자열을 트라이에 삽입
        for(int i=0; i<n; i++) {
            char[] str = br.readLine().toCharArray();
            cur = root;

            for(char ch : str) {
                Node child = cur.next.get(ch);
                if(child == null) { // 경로가 없으면 새 노드 생성
                    child = new Node();
                    cur.next.put(ch, child);
                }
                cur = child;
            }

            // 마지막에 문자열의 끝임을 알리는 플래그 등록
            // 해당 문제에서는 사용하지 않으나, 차후 특정 문자열의 끝을 파악하기 위해 필요한 조치
            cur.isEnd = true;
        }

        int cnt = 0;
        for(int i=0; i<q; i++) {
            char[] queryStr = br.readLine().toCharArray();
            cur = root;

            boolean flag = true;
            for(char ch : queryStr) {
                cur = cur.next.get(ch);
                if(cur == null) { // 경로가 끊기면 어떤 문자열의 접두사도 아님
                    flag = false;
                    break;
                }
            }

            // 마지막까지 경로가 끊기지 않았다면 등록된 문자열들 중 하나 이상의 접두사임
            if(flag) cnt++;
        }

        System.out.println(cnt);
    }

}