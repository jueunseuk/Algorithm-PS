package DataStructure;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main_16614_별모으기 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Queue<long[]> q = new PriorityQueue<>((o1, o2) -> {
            if (o1[1] == o2[1]) {
                return Long.compare(o1[0], o2[0]);
            }
            return Long.compare(o1[1], o2[1]);
        });

        Queue<long[]> available = new PriorityQueue<>((o1, o2) -> {
            if (o1[0] == o2[0]) {
                return Long.compare(o1[1], o2[1]);
            }
            return Long.compare(o1[0], o2[0]);
        });

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            q.offer(new long[] {
                    Long.parseLong(st.nextToken()),
                    Long.parseLong(st.nextToken())
            });
        }

        long cnt = 0;
        long sum = 0;

        while (cnt < m) {
            while (!q.isEmpty() && q.peek()[1] <= cnt) {
                available.offer(q.poll());
            }

            if (available.isEmpty()) {
                System.out.println("IMPOSSIBLE");
                return;
            }

            sum += available.poll()[0];
            cnt++;
        }

        System.out.println(sum);
    }
}