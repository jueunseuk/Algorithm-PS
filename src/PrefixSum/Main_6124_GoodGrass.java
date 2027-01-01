package PrefixSum;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_6124_GoodGrass {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int nr = Integer.parseInt(st.nextToken());
        int nc = Integer.parseInt(st.nextToken());

        int[][] prefix = new int[nr + 1][nc + 1];

        for (int r = 1; r <= nr; r++) {
            st = new StringTokenizer(br.readLine());
            for (int c = 1; c <= nc; c++) {
                int val = Integer.parseInt(st.nextToken());
                prefix[r][c] = val
                        + prefix[r - 1][c]
                        + prefix[r][c - 1]
                        - prefix[r - 1][c - 1];
            }
        }

        int maxSum = -1;
        int bestR = 1;
        int bestC = 1;

        for (int r = 1; r <= nr - 2; r++) {
            for (int c = 1; c <= nc - 2; c++) {
                int r2 = r + 2;
                int c2 = c + 2;
                int sum = prefix[r2][c2]
                        - prefix[r - 1][c2]
                        - prefix[r2][c - 1]
                        + prefix[r - 1][c - 1];

                if (sum > maxSum) {
                    maxSum = sum;
                    bestR = r;
                    bestC = c;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(maxSum).append('\n').append(bestR).append(' ').append(bestC);
        System.out.println(sb.toString().trim());
    }
}