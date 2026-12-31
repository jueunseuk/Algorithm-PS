package DataStructure;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main_17952_과제는끝나지않아2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int result = 0;
        StringTokenizer st;
        Deque<Assign> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            int op = Integer.parseInt(st.nextToken());

            if (op == 1) {
                int score = Integer.parseInt(st.nextToken());
                int time = Integer.parseInt(st.nextToken());
                stack.push(new Assign(score, time));
            }

            if (stack.isEmpty()) continue;

            Assign curr = stack.peek();
            if (curr.remain == 1) {
                result += curr.score;
                stack.pop();
            } else {
                curr.solve();
            }
        }

        System.out.println(result);
    }

    static class Assign {
        int score;
        int remain;

        public Assign(int score, int remain) {
            this.score = score;
            this.remain = remain;
        }

        public void solve() {
            this.remain--;
        }
    }
}