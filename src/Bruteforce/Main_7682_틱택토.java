package Bruteforce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main_7682_틱택토 {

    static final int[][] WIN_LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    public static boolean isWin(char[] arr, char c) {
        for (int[] line : WIN_LINES) {
            if (arr[line[0]] == c && arr[line[1]] == c && arr[line[2]] == c) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();
        while(true) {
            String s = br.readLine();

            if(s.equals("end")) break;

            int xcnt = 0;
            int ocnt = 0;
            int dcnt = 0;

            char[] arr = s.toCharArray();

            for(int i = 0; i < arr.length; i++) {
                if(arr[i] == 'X') xcnt++;
                else if(arr[i] == 'O') ocnt++;
            }
            dcnt = 9 - xcnt - ocnt;

            if(xcnt > ocnt + 1) {
                sb.append("invalid\n");
                continue;
            }

            if(xcnt < ocnt) {
                sb.append("invalid\n");
                continue;
            }

            boolean xWin = isWin(arr, 'X');
            boolean oWin = isWin(arr, 'O');

            boolean flag = false;
            if(xcnt == ocnt+1) {
                if(!oWin && (xWin || dcnt == 0)) {
                    flag = true;
                }
            } else {
                if(!xWin && oWin) {
                    flag = true;
                }
            }

            sb.append(flag ? "valid\n" : "invalid\n");
        }

        System.out.println(sb.toString().trim());
    }
}
