package DataStructure;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_17952_과제는끝나지않아 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int result = 0;
        StringTokenizer st;
        Queue<Assign> q = new PriorityQueue<>();
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            int op = Integer.parseInt(st.nextToken());

            if(op == 1) {
                int score = Integer.parseInt(st.nextToken());
                int time = Integer.parseInt(st.nextToken());
                q.offer(new Assign(i, score, time));
            }

            if(q.isEmpty()) continue;

            Assign curr = q.poll();
            if(curr.remain == 1) {
                result += curr.score;
            } else {
                curr.solve();
                q.offer(curr);
            }
        }

        System.out.println(result);
    }

    static class Assign implements Comparable<Assign> {
        int idx;
        int score;
        int remain;

        public Assign(int idx, int score, int remain) {
            this.idx = idx;
            this.score = score;
            this.remain = remain;
        }

        @Override
        public int compareTo(Assign o) {
            return o.idx - this.idx;
        }

        public void solve() {
            this.remain--;
        }
    }
}
