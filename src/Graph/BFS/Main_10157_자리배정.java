package Graph.BFS;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_10157_자리배정 {
    static final int[] dx = {1, 0, -1, 0};
    static final int[] dy = {0, 1, 0, -1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int col = Integer.parseInt(st.nextToken());
        int row = Integer.parseInt(st.nextToken());

        int target = Integer.parseInt(br.readLine());

        if (target > row * col) {
            System.out.println(0);
            return;
        }

        boolean[][] visit = new boolean[row][col];
        int cnt = 1;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0, 0});
        visit[0][0] = true;

        while (!q.isEmpty()) {
            int[] poll = q.poll();

            if(cnt == target) {
                System.out.println((poll[1]+1) + " " + (poll[0]+1));
                return;
            }

            int dir = poll[2];
            int nx = poll[0] + dx[dir];
            int ny = poll[1] + dy[dir];

            if(nx == row && dir == 0) {
                dir++;
                nx = poll[0] + dx[dir];
                ny = poll[1] + dy[dir];
            } else if(ny == col && dir == 1) {
                dir++;
                nx = poll[0] + dx[dir];
                ny = poll[1] + dy[dir];
            } else if(nx == -1 && dir == 2) {
                dir++;
                nx = poll[0] + dx[dir];
                ny = poll[1] + dy[dir];
            } else if(ny == -1 && dir == 3) {
                dir++;
                dir %= 4;
                nx = poll[0] + dx[dir];
                ny = poll[1] + dy[dir];
            }

            if(visit[nx][ny]) {
                dir++;
                dir %= 4;
                nx = poll[0] + dx[dir];
                ny = poll[1] + dy[dir];
            }

            visit[nx][ny] = true;
            q.offer(new int[] {nx, ny, dir});
            cnt++;
        }
    }
}
