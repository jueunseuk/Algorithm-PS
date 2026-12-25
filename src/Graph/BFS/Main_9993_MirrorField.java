package Graph.BFS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_9993_MirrorField {
    static int row, col;
    static boolean[][] matrix;

    // 아래, 위, 오른, 왼
    static final int[] dx = {1, -1, 0, 0};
    static final int[] dy = {0, 0, 1, -1};

    static int max = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        row = Integer.parseInt(st.nextToken());
        col = Integer.parseInt(st.nextToken());

        matrix = new boolean[row][col];

        String input;
        for(int i = 0; i < row; i++) {
            input = br.readLine();
            for(int j = 0; j < col; j++) {
                matrix[i][j] = input.charAt(j) == '/';
            }
        }

        for(int i = 0; i < row; i++) {
            bfs(i, 0, 2);
            bfs(i, col-1, 3);
        }

        for(int i = 0; i < col; i++) {
            bfs(0, i, 0);
            bfs(row-1, i, 1);
        }

        System.out.println(max);
    }

    private static void bfs(int i, int j, int dir) {
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[] {i, j, dir});
        int cnt = 1;

        while(!q.isEmpty()) {
            int[] poll = q.poll();

            int nd;
            if(!matrix[poll[0]][poll[1]]) {
                switch(poll[2]) {
                    case 0: nd = 2; break;
                    case 1: nd = 3; break;
                    case 2: nd = 0; break;
                    default: nd = 1; break;
                }
            } else {
                switch(poll[2]) {
                    case 0: nd = 3; break;
                    case 1: nd = 2; break;
                    case 2: nd = 1; break;
                    default: nd = 0; break;
                }
            }

            int nx = poll[0] + dx[nd];
            int ny = poll[1] + dy[nd];

            if(nx < 0 || ny < 0 || nx >= row || ny >= col) {
                break;
            }

            q.offer(new int[] {nx, ny, nd});
            cnt++;
        }

        max = Math.max(max, cnt);
    }
}
