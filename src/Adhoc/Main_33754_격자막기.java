package Adhoc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_33754_격자막기 {

    static final int[] dx = {1, 0, 0};
    static final int[] dy = {0, 1, -1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[][] matrix = new int[n][2];
        int[] check = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        for (int i = 0; i < n; i++) {
            matrix[i][0] = Integer.parseInt(st.nextToken());
            check[i] += matrix[i][0];
        }
        st = new StringTokenizer(br.readLine(), " ");
        for (int i = 0; i < n; i++) {
            matrix[i][1] = Integer.parseInt(st.nextToken());
            check[i] += matrix[i][1];
        }

        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visit = new boolean[n][2];
        q.offer(new int[] {0, 0});
        visit[0][0] = true;

        boolean canReach = false;
        while (!q.isEmpty()) {
            int[] poll = q.poll();

            if (poll[0] == n - 1 && poll[1] == 1) {
                canReach = true;
                break;
            }

            for (int delta = 0; delta < 3; delta++) {
                int nx = poll[0] + dx[delta];
                int ny = poll[1] + dy[delta];

                if (ny < 0 || nx >= n || ny >= 2) {
                    continue;
                }

                if (!visit[nx][ny] && matrix[nx][ny] == 1) {
                    visit[nx][ny] = true;
                    q.offer(new int[] {nx, ny});
                }
            }
        }

        if (!canReach) {
            System.out.println(0);
            return;
        }

        int min = 2;
        for (int i = 0; i < n; i++) {
            min = Math.min(min, check[i]);
        }

        System.out.println(min);
    }
}