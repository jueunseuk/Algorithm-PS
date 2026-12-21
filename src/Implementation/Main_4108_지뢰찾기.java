package Implementation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_4108_지뢰찾기 {
    static final int[] dx = {1, -1, 0, 0, 1, 1, -1, -1};
    static final int[] dy = {0, 0, -1, 1, 1, -1, 1, -1};
    static char[][] matrix = new char[100][100];

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));z

        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        while(true) {
            st = new StringTokenizer(br.readLine(), " ");
            int row = Integer.parseInt(st.nextToken());
            int col = Integer.parseInt(st.nextToken());

            if(row == 0 && col == 0) {
                break;
            }

            for(int i = 0; i < row; i++) {
                String str = br.readLine();
                for(int j = 0; j < col; j++) {
                    matrix[i][j] = (str.charAt(j) == '*') ? '*' : '0';
                }
            }

            for(int i = 0; i < row; i++) {
                for(int j = 0; j < col; j++) {
                    if(matrix[i][j] == '*') {
                        for(int delta = 0; delta < 8; delta++) {
                            int nx = i + dx[delta];
                            int ny = j + dy[delta];

                            if(nx < 0 || ny < 0 || nx >= row || ny >= col || matrix[nx][ny] == '*') {
                                continue;
                            }

                            matrix[nx][ny] += 1;
                        }
                    }
                }
            }

            for (int i = 0; i < row; i++) {
                sb.append(matrix[i], 0, col).append('\n');
            }
        }

        System.out.println(sb.toString().trim());
    }
}
