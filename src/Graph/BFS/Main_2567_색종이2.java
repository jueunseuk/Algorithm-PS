package Graph.BFS;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_2567_색종이2 {
    static final int ROW = 102;
    static final int COL = 102;
    static boolean[][] matrix = new boolean[ROW][COL];
    static boolean[][] visit =  new boolean[ROW][COL];

    static final int[] dx = {1, -1, 0, 0};
    static final int[] dy = {0, 0, 1, -1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            int row = Integer.parseInt(st.nextToken())+1;
            int col = Integer.parseInt(st.nextToken())+1;

            for(int a = row; a < row+10; a++) {
                for(int b = col; b < col+10; b++) {
                    matrix[a][b] = true;
                }
            }
        }

        int sum = 0;
        for(int i = 0 ; i < ROW; i++) {
            for(int j = 0; j < COL; j++) {
                if(!visit[i][j] && !matrix[i][j]) {
                    sum += bfs(i, j);
                }
            }
        }

        System.out.println(sum);
    }

    private static int bfs(int i, int j) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{i, j});
        visit[i][j] = true;

        int cnt = 0;
        while(!q.isEmpty()) {
            int[] poll = q.poll();

            for(int delta = 0; delta < 4; delta++) {
                int nx = poll[0] + dx[delta];
                int ny = poll[1] + dy[delta];

                if(nx < 0 || ny < 0 || nx >= ROW || ny >= COL) {
                    continue;
                }

                if(visit[nx][ny]) {
                    continue;
                }


                if(matrix[nx][ny]) {
                    cnt++;
                } else {
                    visit[nx][ny] = true;
                    q.offer(new int[] {nx, ny});
                }
            }
        }

        return cnt;
    }
}
