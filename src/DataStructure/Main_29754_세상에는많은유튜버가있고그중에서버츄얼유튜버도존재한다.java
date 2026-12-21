package DataStructure;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Main_29754_세상에는많은유튜버가있고그중에서버츄얼유튜버도존재한다 {
    static int week;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        week = (m - 1) / 7;

        Map<String, Youtuber> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            String name = st.nextToken();
            int day = Integer.parseInt(st.nextToken());
            int start = toMinutes(st.nextToken());
            int end = toMinutes(st.nextToken());

            int w = (day - 1) / 7;
            int duration = end - start;

            Youtuber yt = map.get(name);
            if (yt == null) {
                yt = new Youtuber(name);
                map.put(name, yt);
            }
            yt.broadcasts[w].cnt++;
            yt.broadcasts[w].sum += duration;
        }

        List<Youtuber> result = new ArrayList<>();
        for (Youtuber yt : map.values()) {
            yt.check();
            if (yt.success) {
                result.add(yt);
            }
        }

        if (result.isEmpty()) {
            System.out.println(-1);
            return;
        }

        Collections.sort(result);
        StringBuilder sb = new StringBuilder();
        for (Youtuber yt : result) {
            sb.append(yt.name).append('\n');
        }
        System.out.print(sb);
    }

    static int toMinutes(String time) {
        int idx = time.indexOf(':');
        int h = Integer.parseInt(time.substring(0, idx));
        int min = Integer.parseInt(time.substring(idx + 1));
        return h * 60 + min;
    }

    static class Youtuber implements Comparable<Youtuber> {
        String name;
        Broadcast[] broadcasts;
        boolean success = false;

        public Youtuber(String name) {
            this.name = name;
            broadcasts = new Broadcast[week + 1];
            for (int i = 0; i <= week; i++) {
                broadcasts[i] = new Broadcast(0, 0);
            }
        }

        public void check() {
            for (int i = 0; i <= week; i++) {
                if (broadcasts[i].cnt < 5 || broadcasts[i].sum < 3600) {
                    success = false;
                    return;
                }
            }
            success = true;
        }

        @Override
        public int compareTo(Youtuber o) {
            return this.name.compareTo(o.name);
        }
    }

    static class Broadcast {
        int cnt;
        int sum;

        public Broadcast(int cnt, int sum) {
            this.cnt = cnt;
            this.sum = sum;
        }
    }
}