package DataStructure;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_27160_할리갈리 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        long[] sum = new long[4];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            String f = st.nextToken();
            int cnt = Integer.parseInt(st.nextToken());
            if(f.equals("BANANA")) {
                sum[0] += cnt;
            } else if(f.equals("PLUM")) {
                sum[1] += cnt;
            } else if(f.equals("LIME")) {
                sum[2] += cnt;
            } else {
                sum[3] += cnt;
            }
        }

        for(int i = 0; i < 4; i++) {
            if(sum[i] == 5) {
                System.out.println("YES");
                return;
            }
        }

        System.out.println("NO");
    }
}
