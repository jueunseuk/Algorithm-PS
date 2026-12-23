package Implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_14732_행사장대여 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        boolean[][] matrix = new boolean[501][501];

        StringTokenizer st;
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            int sx = Integer.parseInt(st.nextToken());
            int sy = Integer.parseInt(st.nextToken());
            int ex = Integer.parseInt(st.nextToken());
            int ey = Integer.parseInt(st.nextToken());

            for(int a = sx; a < ex; a++) {
                for(int b = sy; b < ey; b++) {
                    matrix[a][b] = true;
                }
            }
        }

        int cnt = 0;
        for(int i = 0; i <= 500; i++) {
            for(int j = 0; j <= 500; j++) {
                if(matrix[i][j]) {
                    cnt++;
                }
            }
        }

        System.out.println(cnt);
    }
}