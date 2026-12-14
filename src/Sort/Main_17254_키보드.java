package Sort;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main_17254_키보드 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        List<Input> inputs = new ArrayList<>();
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            inputs.add(
                    new Input(
                            Integer.parseInt(st.nextToken()),
                            Integer.parseInt(st.nextToken()),
                            st.nextToken().charAt(0)
                    )
            );
        }

        Collections.sort(inputs);

        StringBuilder sb = new StringBuilder();
        for(Input i : inputs) {
            sb.append(i.c);
        }

        System.out.println(sb.toString().trim());
    }

    static class Input implements Comparable<Input> {
        @Override
        public int compareTo(Input o) {
            if(this.time == o.time) {
                return this.keyboard - o.keyboard;
            }
            return this.time - o.time;
        }

        int keyboard;
        int time;
        char c;

        public Input(int keyboard, int time, char c) {
            this.keyboard = keyboard;
            this.time = time;
            this.c = c;
        }
    }
}
