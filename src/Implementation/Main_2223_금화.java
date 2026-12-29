package Implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_2223_금화 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int min = Integer.MAX_VALUE;
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int dist = Integer.parseInt(st.nextToken());
            int vel = Integer.parseInt(st.nextToken());
            min = Math.min(min, (dist-1) / vel);
        }

        if(min == 0) {
            System.out.println(0);
        } else if(t > min) {
            System.out.println((min+(t-min)/2) * x);
        } else {
            System.out.println(t*x);
        }
    }
}
