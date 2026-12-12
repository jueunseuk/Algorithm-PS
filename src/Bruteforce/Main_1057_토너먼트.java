package Bruteforce;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_1057_토너먼트 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n = Integer.parseInt(st.nextToken());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            q.offer(new int[] {i, 1});
        }

        while (q.size() >= 2) {
            int[] first = q.poll();
            int[] second = (!q.isEmpty() && first[1] == q.peek()[1]) ? q.poll() : null;

            if (second == null) {
                q.offer(new int[] {first[0], first[1] + 1});
                continue;
            }

            if (first[0] == a && second[0] == b) {
                System.out.println(first[1]);
                return;
            }

            if (first[0] == a || second[0] == a) {
                q.offer(new int[] {a, first[1] + 1});
            } else if (first[0] == b || second[0] == b) {
                q.offer(new int[] {b, first[1] + 1});
            } else {
                q.offer(new int[] {first[0], first[1] + 1});
            }
        }

        System.out.println(-1);
    }
}