package Implementation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main_8989_시계 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();
        for (int t = 0; t < T; t++) {
            int[][] origin = new int[5][3];
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int i = 0; i < 5; i++) {
                String[] time = st.nextToken().split(":");
                int hour = Integer.parseInt(time[0]);
                int minute = Integer.parseInt(time[1]);

                origin[i][0] = hour;
                origin[i][1] = minute;

                int h = (hour % 12) * 60 + minute;
                int m = minute * 12;
                int gap = Math.abs(h - m);
                origin[i][2] = Math.min(gap, 720 - gap);
            }

            Arrays.sort(origin, (o1, o2) -> {
                if (o1[2] != o2[2]) return Integer.compare(o1[2], o2[2]);
                if (o1[0] != o2[0]) return Integer.compare(o1[0], o2[0]);
                return Integer.compare(o1[1], o2[1]);
            });

            sb.append(String.format("%02d:%02d\n", origin[2][0], origin[2][1]));
        }

        System.out.print(sb.toString().trim());
    }
}